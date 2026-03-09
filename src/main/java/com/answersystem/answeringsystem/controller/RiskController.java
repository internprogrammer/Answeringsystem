package com.answersystem.answeringsystem.controller;

import com.answersystem.answeringsystem.common.ApiResponse;
import com.answersystem.answeringsystem.dto.RiskReportRequest;
import com.answersystem.answeringsystem.dto.RiskReviewRequest;
import com.answersystem.answeringsystem.entity.RiskReport;
import com.answersystem.answeringsystem.service.RiskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 风险检测与预警接口。
 */
@RestController
@RequestMapping("/api/risk")
public class RiskController {
	private final RiskService riskService;

	public RiskController(RiskService riskService) {
		this.riskService = riskService;
	}

	@PostMapping("/report")
	public ApiResponse<RiskReport> report(@Valid @RequestBody RiskReportRequest request) {
		return ApiResponse.ok(riskService.report(request));
	}

	@GetMapping("/reports")
	public ApiResponse<List<RiskReport>> listAll() {
		return ApiResponse.ok(riskService.listAll());
	}

	@GetMapping("/user/{userId}")
	public ApiResponse<List<RiskReport>> listByUser(@PathVariable Long userId) {
		return ApiResponse.ok(riskService.listByUser(userId));
	}

	@GetMapping("/reports/pending")
	public ApiResponse<List<RiskReport>> listPending() {
		return ApiResponse.ok(riskService.listPending());
	}

	@PostMapping("/review/{reportId}")
	public ApiResponse<RiskReport> review(@PathVariable Long reportId,
										  @Valid @RequestBody RiskReviewRequest request) {
		return ApiResponse.ok(riskService.review(reportId, request));
	}
}
