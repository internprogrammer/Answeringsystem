package com.answersystem.answeringsystem.service;

import com.answersystem.answeringsystem.common.ServiceException;
import com.answersystem.answeringsystem.dto.CaseCommentRequest;
import com.answersystem.answeringsystem.dto.CaseRequest;
import com.answersystem.answeringsystem.entity.FraudCase;
import com.answersystem.answeringsystem.entity.FraudCaseComment;
import com.answersystem.answeringsystem.repository.FraudCaseCommentRepository;
import com.answersystem.answeringsystem.repository.FraudCaseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 案例库业务。
 */
@Service
public class FraudCaseService {
	private final FraudCaseRepository caseRepository;
	private final FraudCaseCommentRepository commentRepository;
	private final UserService userService;

	public FraudCaseService(FraudCaseRepository caseRepository,
							FraudCaseCommentRepository commentRepository,
							UserService userService) {
		this.caseRepository = caseRepository;
		this.commentRepository = commentRepository;
		this.userService = userService;
	}

	public List<FraudCase> list(String fraudType) {
		if (fraudType == null || fraudType.isBlank()) {
			return caseRepository.findAllByOrderByCreatedAtDesc();
		}
		return caseRepository.findByFraudTypeOrderByCreatedAtDesc(fraudType);
	}

	@Transactional
	public FraudCase detail(Long id) {
		FraudCase fraudCase = caseRepository.findById(id)
			.orElseThrow(() -> new ServiceException("案例不存在"));
		fraudCase.setViewCount(fraudCase.getViewCount() + 1);
		return caseRepository.save(fraudCase);
	}

	@Transactional
	public FraudCase create(CaseRequest request) {
		userService.requireAdmin(request.getAdminId());
		FraudCase fraudCase = new FraudCase();
		fraudCase.setTitle(request.getTitle());
		fraudCase.setImageUrl(request.getImageUrl());
		fraudCase.setFraudType(request.getFraudType());
		fraudCase.setDescription(request.getDescription());
		fraudCase.setMethod(request.getMethod());
		fraudCase.setProcess(request.getProcess());
		fraudCase.setPrevention(request.getPrevention());
		fraudCase.setSource(request.getSource());
		fraudCase.setCreatedBy(request.getAdminId());
		return caseRepository.save(fraudCase);
	}

	@Transactional
	public FraudCase update(Long id, CaseRequest request) {
		userService.requireAdmin(request.getAdminId());
		FraudCase fraudCase = caseRepository.findById(id)
			.orElseThrow(() -> new ServiceException("案例不存在"));
		fraudCase.setTitle(request.getTitle());
		fraudCase.setImageUrl(request.getImageUrl());
		fraudCase.setFraudType(request.getFraudType());
		fraudCase.setDescription(request.getDescription());
		fraudCase.setMethod(request.getMethod());
		fraudCase.setProcess(request.getProcess());
		fraudCase.setPrevention(request.getPrevention());
		fraudCase.setSource(request.getSource());
		return caseRepository.save(fraudCase);
	}

	@Transactional
	public void delete(Long id, Long adminId) {
		userService.requireAdmin(adminId);
		if (!caseRepository.existsById(id)) {
			throw new ServiceException("案例不存在");
		}
		caseRepository.deleteById(id);
	}

	@Transactional
	public FraudCaseComment addComment(CaseCommentRequest request) {
		userService.getUserOrThrow(request.getUserId());
		caseRepository.findById(request.getCaseId())
			.orElseThrow(() -> new ServiceException("案例不存在"));
		FraudCaseComment comment = new FraudCaseComment();
		comment.setCaseId(request.getCaseId());
		comment.setUserId(request.getUserId());
		comment.setContent(request.getContent());
		return commentRepository.save(comment);
	}

	public List<FraudCaseComment> listComments(Long caseId) {
		return commentRepository.findByCaseIdOrderByCreatedAtDesc(caseId);
	}
}
