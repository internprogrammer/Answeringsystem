package com.answersystem.answeringsystem.controller;

import com.answersystem.answeringsystem.common.ApiResponse;
import com.answersystem.answeringsystem.dto.LoginRequest;
import com.answersystem.answeringsystem.dto.RegisterRequest;
import com.answersystem.answeringsystem.dto.UserView;
import com.answersystem.answeringsystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 注册与登录接口。
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	private final UserService userService;

	public AuthController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping("/register")
	public ApiResponse<UserView> register(@Valid @RequestBody RegisterRequest request) {
		UserView user = userService.register(
			request.getStudentNo(),
			request.getUsername(),
			request.getPassword(),
			request.getCaptcha()
		);
		return ApiResponse.ok(user);
	}

	@PostMapping("/login")
	public ApiResponse<UserView> login(@Valid @RequestBody LoginRequest request) {
		return ApiResponse.ok(userService.login(request.getStudentNo(), request.getPassword()));
	}
}
