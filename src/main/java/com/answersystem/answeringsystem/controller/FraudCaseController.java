package com.answersystem.answeringsystem.controller;

import com.answersystem.answeringsystem.common.ApiResponse;
import com.answersystem.answeringsystem.dto.CaseCommentRequest;
import com.answersystem.answeringsystem.dto.CaseRequest;
import com.answersystem.answeringsystem.entity.FraudCase;
import com.answersystem.answeringsystem.entity.FraudCaseComment;
import com.answersystem.answeringsystem.service.FraudCaseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 案例库接口。
 */
@RestController
@RequestMapping("/api/cases")
public class FraudCaseController {
	private final FraudCaseService fraudCaseService;

	public FraudCaseController(FraudCaseService fraudCaseService) {
		this.fraudCaseService = fraudCaseService;
	}

	@GetMapping
	public ApiResponse<List<FraudCase>> list(@RequestParam(required = false) String fraudType) {
		return ApiResponse.ok(fraudCaseService.list(fraudType));
	}

	@GetMapping("/{id}")
	public ApiResponse<FraudCase> detail(@PathVariable Long id) {
		return ApiResponse.ok(fraudCaseService.detail(id));
	}

	@PostMapping
	public ApiResponse<FraudCase> create(@Valid @RequestBody CaseRequest request) {
		return ApiResponse.ok(fraudCaseService.create(request));
	}

	@PutMapping("/{id}")
	public ApiResponse<FraudCase> update(@PathVariable Long id, @Valid @RequestBody CaseRequest request) {
		return ApiResponse.ok(fraudCaseService.update(id, request));
	}

	@DeleteMapping("/{id}")
	public ApiResponse<Void> delete(@PathVariable Long id, @RequestParam Long adminId) {
		fraudCaseService.delete(id, adminId);
		return ApiResponse.ok(null);
	}

	@PostMapping("/comment")
	public ApiResponse<FraudCaseComment> addComment(@Valid @RequestBody CaseCommentRequest request) {
		return ApiResponse.ok(fraudCaseService.addComment(request));
	}

	@GetMapping("/{caseId}/comments")
	public ApiResponse<List<FraudCaseComment>> listComments(@PathVariable Long caseId) {
		return ApiResponse.ok(fraudCaseService.listComments(caseId));
	}
}
