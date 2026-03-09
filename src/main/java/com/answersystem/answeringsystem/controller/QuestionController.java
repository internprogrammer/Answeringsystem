package com.answersystem.answeringsystem.controller;

import com.answersystem.answeringsystem.common.ApiResponse;
import com.answersystem.answeringsystem.dto.QuestionRequest;
import com.answersystem.answeringsystem.entity.TestQuestion;
import com.answersystem.answeringsystem.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 题库管理接口。
 */
@RestController
@RequestMapping("/api/questions")
public class QuestionController {
	private final QuestionService questionService;

	public QuestionController(QuestionService questionService) {
		this.questionService = questionService;
	}

	@GetMapping
	public ApiResponse<List<TestQuestion>> listAll() {
		return ApiResponse.ok(questionService.listAll());
	}

	@PostMapping
	public ApiResponse<TestQuestion> create(@Valid @RequestBody QuestionRequest request) {
		return ApiResponse.ok(questionService.create(request));
	}

	@PutMapping("/{id}")
	public ApiResponse<TestQuestion> update(@PathVariable Long id, @Valid @RequestBody QuestionRequest request) {
		return ApiResponse.ok(questionService.update(id, request));
	}

	@DeleteMapping("/{id}")
	public ApiResponse<Void> delete(@PathVariable Long id, @RequestParam Long adminId) {
		questionService.delete(id, adminId);
		return ApiResponse.ok(null);
	}
}
