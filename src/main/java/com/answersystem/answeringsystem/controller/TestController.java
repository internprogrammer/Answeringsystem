package com.answersystem.answeringsystem.controller;

import com.answersystem.answeringsystem.common.ApiResponse;
import com.answersystem.answeringsystem.dto.QuestionDiscussionRequest;
import com.answersystem.answeringsystem.dto.TestStartRequest;
import com.answersystem.answeringsystem.dto.TestStartResponse;
import com.answersystem.answeringsystem.dto.TestSubmitRequest;
import com.answersystem.answeringsystem.dto.TestSubmitResponse;
import com.answersystem.answeringsystem.dto.WrongQuestionView;
import com.answersystem.answeringsystem.entity.QuestionDiscussion;
import com.answersystem.answeringsystem.entity.TestQuestion;
import com.answersystem.answeringsystem.service.TestService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 互动测试接口。
 */
@RestController
@RequestMapping("/api/tests")
public class TestController {
	private final TestService testService;

	public TestController(TestService testService) {
		this.testService = testService;
	}

	@PostMapping("/start")
	public ApiResponse<TestStartResponse> start(@Valid @RequestBody TestStartRequest request) {
		return ApiResponse.ok(testService.startTest(request));
	}

	@PostMapping("/submit")
	public ApiResponse<TestSubmitResponse> submit(@Valid @RequestBody TestSubmitRequest request) {
		return ApiResponse.ok(testService.submitTest(request));
	}

	@PostMapping("/discussion")
	public ApiResponse<QuestionDiscussion> addDiscussion(@Valid @RequestBody QuestionDiscussionRequest request) {
		return ApiResponse.ok(testService.addDiscussion(request));
	}

	@GetMapping("/discussion/{questionId}")
	public ApiResponse<List<QuestionDiscussion>> listDiscussions(@PathVariable Long questionId) {
		return ApiResponse.ok(testService.listDiscussions(questionId));
	}

	@GetMapping("/question-stats")
	public ApiResponse<List<TestQuestion>> questionStats() {
		return ApiResponse.ok(testService.listQuestionStats());
	}

	@GetMapping("/wrong-questions/{userId}")
	public ApiResponse<List<WrongQuestionView>> wrongQuestions(@PathVariable Long userId) {
		return ApiResponse.ok(testService.listWrongQuestions(userId));
	}
}
