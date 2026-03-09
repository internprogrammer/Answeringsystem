package com.answersystem.answeringsystem.service;

import com.answersystem.answeringsystem.common.ServiceException;
import com.answersystem.answeringsystem.config.AppProperties;
import com.answersystem.answeringsystem.dto.RiskReportRequest;
import com.answersystem.answeringsystem.dto.RiskReviewRequest;
import com.answersystem.answeringsystem.entity.RiskLevel;
import com.answersystem.answeringsystem.entity.RiskReport;
import com.answersystem.answeringsystem.entity.RiskStatus;
import com.answersystem.answeringsystem.repository.RiskReportRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 风险检测与审核业务。
 */
@Service
public class RiskService {
	private final RiskReportRepository reportRepository;
	private final UserService userService;
	private final AppProperties appProperties;

	public RiskService(RiskReportRepository reportRepository,
					   UserService userService,
					   AppProperties appProperties) {
		this.reportRepository = reportRepository;
		this.userService = userService;
		this.appProperties = appProperties;
	}

	@Transactional
	public RiskReport report(RiskReportRequest request) {
		userService.getUserOrThrow(request.getUserId());
		RiskReport report = new RiskReport();
		report.setUserId(request.getUserId());
		report.setContent(request.getContent());
		report.setRiskLevel(matchRiskLevel(request.getContent()));
		report.setStatus(RiskStatus.PENDING);
		return reportRepository.save(report);
	}

	public List<RiskReport> listAll() {
		return reportRepository.findAllByOrderByCreatedAtDesc();
	}

	public List<RiskReport> listByUser(Long userId) {
		userService.getUserOrThrow(userId);
		return reportRepository.findByUserIdOrderByCreatedAtDesc(userId);
	}

	public List<RiskReport> listPending() {
		return reportRepository.findByStatusOrderByCreatedAtDesc(RiskStatus.PENDING);
	}

	@Transactional
	public RiskReport review(Long reportId, RiskReviewRequest request) {
		userService.requireAdmin(request.getAdminId());
		RiskReport report = reportRepository.findById(reportId)
			.orElseThrow(() -> new ServiceException("举报不存在"));
		report.setStatus(request.getStatus());
		report.setRiskLevel(request.getRiskLevel());
		report.setAdminRemark(request.getAdminRemark());
		return reportRepository.save(report);
	}

	private RiskLevel matchRiskLevel(String content) {
		int hit = 0;
		for (String keyword : appProperties.getRisk().getKeywords()) {
			if (content.contains(keyword)) {
				hit++;
			}
		}
		if (hit >= 2) {
			return RiskLevel.HIGH;
		}
		if (hit == 1) {
			return RiskLevel.MEDIUM;
		}
		return RiskLevel.LOW;
	}
}
