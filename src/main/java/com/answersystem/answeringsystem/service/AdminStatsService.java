package com.answersystem.answeringsystem.service;

import com.answersystem.answeringsystem.dto.AdminStatsResponse;
import com.answersystem.answeringsystem.dto.QuestionStatView;
import com.answersystem.answeringsystem.entity.TestQuestion;
import com.answersystem.answeringsystem.entity.UserRole;
import com.answersystem.answeringsystem.repository.FraudCaseRepository;
import com.answersystem.answeringsystem.repository.KnowledgeArticleRepository;
import com.answersystem.answeringsystem.repository.TestQuestionRepository;
import com.answersystem.answeringsystem.repository.TestRecordRepository;
import com.answersystem.answeringsystem.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 后台统计业务。
 */
@Service
public class AdminStatsService {
	private final UserRepository userRepository;
	private final KnowledgeArticleRepository articleRepository;
	private final FraudCaseRepository caseRepository;
	private final TestRecordRepository recordRepository;
	private final TestQuestionRepository questionRepository;
	private final UserService userService;

	public AdminStatsService(UserRepository userRepository,
							 KnowledgeArticleRepository articleRepository,
							 FraudCaseRepository caseRepository,
							 TestRecordRepository recordRepository,
							 TestQuestionRepository questionRepository,
							 UserService userService) {
		this.userRepository = userRepository;
		this.articleRepository = articleRepository;
		this.caseRepository = caseRepository;
		this.recordRepository = recordRepository;
		this.questionRepository = questionRepository;
		this.userService = userService;
	}

	public AdminStatsResponse getStats(Long adminId) {
		userService.requireAdmin(adminId);
		AdminStatsResponse response = new AdminStatsResponse();
		response.setTotalUsers(userRepository.count());
		response.setTotalStudents(userRepository.countByRole(UserRole.STUDENT));
		response.setTotalArticles(articleRepository.count());
		response.setTotalCases(caseRepository.count());
		response.setTotalTests(recordRepository.count());
		response.setQuestionStats(questionRepository.findAll().stream()
			.map(this::toView)
			.collect(Collectors.toList()));
		return response;
	}

	private QuestionStatView toView(TestQuestion question) {
		QuestionStatView view = new QuestionStatView();
		view.setQuestionId(question.getId());
		view.setContent(question.getContent());
		view.setTotalAttempts(question.getTotalAttempts());
		view.setWrongAttempts(question.getWrongAttempts());
		view.setDiscussionCount(question.getDiscussionCount());
		return view;
	}
}
