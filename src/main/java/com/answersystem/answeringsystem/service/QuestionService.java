package com.answersystem.answeringsystem.service;

import com.answersystem.answeringsystem.common.ServiceException;
import com.answersystem.answeringsystem.dto.QuestionRequest;
import com.answersystem.answeringsystem.entity.TestQuestion;
import com.answersystem.answeringsystem.repository.TestQuestionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 题库管理业务。
 */
@Service
public class QuestionService {
	private final TestQuestionRepository questionRepository;
	private final UserService userService;

	public QuestionService(TestQuestionRepository questionRepository, UserService userService) {
		this.questionRepository = questionRepository;
		this.userService = userService;
	}

	public List<TestQuestion> listAll() {
		return questionRepository.findAll();
	}

	@Transactional
	public TestQuestion create(QuestionRequest request) {
		userService.requireAdmin(request.getAdminId());
		TestQuestion question = new TestQuestion();
		question.setCategory(request.getCategory());
		question.setContent(request.getContent());
		question.setOptionA(request.getOptionA());
		question.setOptionB(request.getOptionB());
		question.setOptionC(request.getOptionC());
		question.setOptionD(request.getOptionD());
		question.setCorrectOption(request.getCorrectOption());
		question.setAnalysis(request.getAnalysis());
		question.setPublished(request.isPublished());
		question.setCreatedBy(request.getAdminId());
		return questionRepository.save(question);
	}

	@Transactional
	public TestQuestion update(Long id, QuestionRequest request) {
		userService.requireAdmin(request.getAdminId());
		TestQuestion question = questionRepository.findById(id)
			.orElseThrow(() -> new ServiceException("题目不存在"));
		question.setCategory(request.getCategory());
		question.setContent(request.getContent());
		question.setOptionA(request.getOptionA());
		question.setOptionB(request.getOptionB());
		question.setOptionC(request.getOptionC());
		question.setOptionD(request.getOptionD());
		question.setCorrectOption(request.getCorrectOption());
		question.setAnalysis(request.getAnalysis());
		question.setPublished(request.isPublished());
		return questionRepository.save(question);
	}

	@Transactional
	public void delete(Long id, Long adminId) {
		userService.requireAdmin(adminId);
		if (!questionRepository.existsById(id)) {
			throw new ServiceException("题目不存在");
		}
		questionRepository.deleteById(id);
	}
}
