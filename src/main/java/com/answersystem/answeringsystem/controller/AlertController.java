package com.answersystem.answeringsystem.controller;

import com.answersystem.answeringsystem.common.ApiResponse;
import com.answersystem.answeringsystem.dto.AlertRequest;
import com.answersystem.answeringsystem.entity.AlertNotice;
import com.answersystem.answeringsystem.service.AlertService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 预警通知接口。
 */
@RestController
@RequestMapping("/api/alerts")
public class AlertController {
	private final AlertService alertService;

	public AlertController(AlertService alertService) {
		this.alertService = alertService;
	}

	@PostMapping
	public ApiResponse<AlertNotice> publish(@Valid @RequestBody AlertRequest request) {
		return ApiResponse.ok(alertService.publish(request));
	}

	@GetMapping("/active")
	public ApiResponse<List<AlertNotice>> listActive() {
		return ApiResponse.ok(alertService.listActive());
	}

	@GetMapping("/latest/{userId}")
	public ApiResponse<AlertNotice> latest(@PathVariable Long userId) {
		return ApiResponse.ok(alertService.getLatestForUser(userId));
	}

	@PostMapping("/close")
	public ApiResponse<Void> close(@RequestParam Long alertId, @RequestParam Long userId) {
		alertService.closeAlert(alertId, userId);
		return ApiResponse.ok(null);
	}
}
