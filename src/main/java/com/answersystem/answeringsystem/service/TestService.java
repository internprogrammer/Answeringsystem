package com.answersystem.answeringsystem.service;

import com.answersystem.answeringsystem.common.ServiceException;
import com.answersystem.answeringsystem.config.AppProperties;
import com.answersystem.answeringsystem.dto.*;
import com.answersystem.answeringsystem.entity.QuestionDiscussion;
import com.answersystem.answeringsystem.entity.TestQuestion;
import com.answersystem.answeringsystem.entity.TestRecord;
import com.answersystem.answeringsystem.entity.TestRecordItem;
import com.answersystem.answeringsystem.repository.QuestionDiscussionRepository;
import com.answersystem.answeringsystem.repository.TestQuestionRepository;
import com.answersystem.answeringsystem.repository.TestRecordItemRepository;
import com.answersystem.answeringsystem.repository.TestRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 测试与讨论业务。
 */
@Service
public class TestService {
	private final TestQuestionRepository questionRepository;
	private final TestRecordRepository recordRepository;
	private final TestRecordItemRepository recordItemRepository;
	private final QuestionDiscussionRepository discussionRepository;
	private final UserService userService;
	private final AppProperties appProperties;

	public TestService(TestQuestionRepository questionRepository,
					   TestRecordRepository recordRepository,
					   TestRecordItemRepository recordItemRepository,
					   QuestionDiscussionRepository discussionRepository,
					   UserService userService,
					   AppProperties appProperties) {
		this.questionRepository = questionRepository;
		this.recordRepository = recordRepository;
		this.recordItemRepository = recordItemRepository;
		this.discussionRepository = discussionRepository;
		this.userService = userService;
		this.appProperties = appProperties;
	}

	public TestStartResponse startTest(TestStartRequest request) {
		userService.getUserOrThrow(request.getUserId());
		int size = resolveSize(request);
		List<TestQuestion> questions = selectQuestions(request, size);
		if (questions.isEmpty()) {
			throw new ServiceException("题库暂无数据");
		}
		TestStartResponse response = new TestStartResponse();
		response.setTestType(request.getTestType());
		response.setTimeLimitSeconds(resolveTimeLimit(request));
		response.setQuestions(questions.stream().map(this::toView).collect(Collectors.toList()));
		return response;
	}

	@Transactional
	public TestSubmitResponse submitTest(TestSubmitRequest request) {
		userService.getUserOrThrow(request.getUserId());
		if (request.getAnswers().isEmpty()) {
			throw new ServiceException("答案不能为空");
		}
		Map<Long, TestQuestion> questionMap = questionRepository.findAllById(
			request.getAnswers().stream().map(AnswerItem::getQuestionId).collect(Collectors.toSet())
		).stream().collect(Collectors.toMap(TestQuestion::getId, item -> item));

		int correctCount = 0;
		List<WrongQuestionView> wrongQuestions = new ArrayList<>();

		TestRecord record = new TestRecord();
		record.setUserId(request.getUserId());
		record.setTestType(request.getTestType());
		record.setTotalQuestions(request.getAnswers().size());
		record.setDurationSeconds(request.getDurationSeconds());
		record.setCategories(request.getCategories() == null ? null : String.join(",", request.getCategories()));
		recordRepository.save(record);

		for (AnswerItem answerItem : request.getAnswers()) {
			TestQuestion question = questionMap.get(answerItem.getQuestionId());
			if (question == null) {
				throw new ServiceException("题目不存在");
			}
			String answer = normalizeAnswer(answerItem.getAnswer());
			boolean correct = answer.equalsIgnoreCase(question.getCorrectOption());
			if (correct) {
				correctCount++;
			} else {
				WrongQuestionView wrongView = new WrongQuestionView();
				wrongView.setQuestionId(question.getId());
				wrongView.setContent(question.getContent());
				wrongView.setCorrectOption(question.getCorrectOption());
				wrongView.setAnalysis(question.getAnalysis());
				wrongView.setUserAnswer(answer);
				wrongQuestions.add(wrongView);
			}

			// 更新题目统计
			question.setTotalAttempts(question.getTotalAttempts() + 1);
			if (!correct) {
				question.setWrongAttempts(question.getWrongAttempts() + 1);
			}
			questionRepository.save(question);

			TestRecordItem item = new TestRecordItem();
			item.setRecordId(record.getId());
			item.setQuestionId(question.getId());
			item.setUserAnswer(answer);
			item.setCorrect(correct);
			recordItemRepository.save(item);
		}

		int score = correctCount * 10; // 每题10分，便于直观展示
		record.setScore(score);
		recordRepository.save(record);

		// 积分增加规则：积分等于得分
		int points = userService.addPoints(request.getUserId(), score).getPoints();

		TestSubmitResponse response = new TestSubmitResponse();
		response.setScore(score);
		response.setTotalQuestions(request.getAnswers().size());
		response.setWrongQuestions(wrongQuestions);
		response.setPoints(points);
		response.setRank(userService.calculateRank(request.getUserId()));
		return response;
	}

	@Transactional
	public QuestionDiscussion addDiscussion(QuestionDiscussionRequest request) {
		userService.getUserOrThrow(request.getUserId());
		TestQuestion question = questionRepository.findById(request.getQuestionId())
			.orElseThrow(() -> new ServiceException("题目不存在"));
		QuestionDiscussion discussion = new QuestionDiscussion();
		discussion.setQuestionId(request.getQuestionId());
		discussion.setUserId(request.getUserId());
		discussion.setContent(request.getContent());
		question.setDiscussionCount(question.getDiscussionCount() + 1);
		questionRepository.save(question);
		return discussionRepository.save(discussion);
	}

	public List<QuestionDiscussion> listDiscussions(Long questionId) {
		return discussionRepository.findByQuestionIdOrderByCreatedAtDesc(questionId);
	}

	public List<TestQuestion> listQuestionStats() {
		return questionRepository.findAll();
	}

	public List<WrongQuestionView> listWrongQuestions(Long userId) {
		userService.getUserOrThrow(userId);
		List<TestRecord> records = recordRepository.findByUserIdOrderByCreatedAtDesc(userId);
		if (records.isEmpty()) {
			return List.of();
		}
		Map<Long, String> userAnswers = new LinkedHashMap<>();
		for (TestRecord record : records) {
			List<TestRecordItem> items = recordItemRepository.findByRecordIdAndCorrectFalse(record.getId());
			for (TestRecordItem item : items) {
				userAnswers.put(item.getQuestionId(), item.getUserAnswer());
			}
		}
		if (userAnswers.isEmpty()) {
			return List.of();
		}
		Map<Long, TestQuestion> questionMap = questionRepository.findAllById(userAnswers.keySet()).stream()
			.collect(Collectors.toMap(TestQuestion::getId, question -> question));
		List<WrongQuestionView> result = new ArrayList<>();
		for (Long questionId : userAnswers.keySet()) {
			TestQuestion question = questionMap.get(questionId);
			if (question == null) {
				continue;
			}
			WrongQuestionView view = new WrongQuestionView();
			view.setQuestionId(question.getId());
			view.setContent(question.getContent());
			view.setCorrectOption(question.getCorrectOption());
			view.setAnalysis(question.getAnalysis());
			view.setUserAnswer(userAnswers.get(question.getId()));
			result.add(view);
		}
		return result;
	}

	private int resolveSize(TestStartRequest request) {
		return switch (request.getTestType()) {
			case RANDOM -> appProperties.getTest().getRandomSize();
			case TIMED -> appProperties.getTest().getTimedSize();
			case PERSONALIZED -> appProperties.getTest().getPersonalizedSize();
		};
	}

	private int resolveTimeLimit(TestStartRequest request) {
		if (request.getTestType() == com.answersystem.answeringsystem.entity.TestType.TIMED) {
			return appProperties.getTest().getTimedSeconds();
		}
		return 0;
	}

	private List<TestQuestion> selectQuestions(TestStartRequest request, int size) {
		if (request.getTestType() == com.answersystem.answeringsystem.entity.TestType.PERSONALIZED
			&& request.getCategories() != null && !request.getCategories().isEmpty()) {
			List<TestQuestion> selected = questionRepository.findRandomQuestionsByCategories(request.getCategories(), size);
			if (selected.size() < size) {
				// 不足时补充随机题
				List<TestQuestion> extra = questionRepository.findRandomQuestions(size - selected.size());
				Set<Long> existed = selected.stream().map(TestQuestion::getId).collect(Collectors.toSet());
				for (TestQuestion question : extra) {
					if (existed.add(question.getId())) {
						selected.add(question);
					}
				}
			}
			return selected;
		}
		return questionRepository.findRandomQuestions(size);
	}

	private TestQuestionView toView(TestQuestion question) {
		TestQuestionView view = new TestQuestionView();
		view.setId(question.getId());
		view.setCategory(question.getCategory());
		view.setContent(question.getContent());
		view.setOptionA(question.getOptionA());
		view.setOptionB(question.getOptionB());
		view.setOptionC(question.getOptionC());
		view.setOptionD(question.getOptionD());
		return view;
	}

	private String normalizeAnswer(String answer) {
		return answer == null ? "" : answer.trim().toUpperCase(Locale.ROOT);
	}
}
