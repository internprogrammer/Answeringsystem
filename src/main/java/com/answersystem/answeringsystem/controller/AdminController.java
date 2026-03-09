package com.answersystem.answeringsystem.controller;

import com.answersystem.answeringsystem.common.ApiResponse;
import com.answersystem.answeringsystem.dto.AdminResetPasswordRequest;
import com.answersystem.answeringsystem.dto.AdminStatsResponse;
import com.answersystem.answeringsystem.dto.AdminUpdateUserRequest;
import com.answersystem.answeringsystem.dto.UserView;
import com.answersystem.answeringsystem.service.AdminStatsService;
import com.answersystem.answeringsystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 后台管理员接口。
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {
	private final UserService userService;
	private final AdminStatsService adminStatsService;

	public AdminController(UserService userService, AdminStatsService adminStatsService) {
		this.userService = userService;
		this.adminStatsService = adminStatsService;
	}

	@GetMapping("/users")
	public ApiResponse<List<UserView>> listUsers(@RequestParam Long adminId) {
		return ApiResponse.ok(userService.listUsers(adminId));
	}

	@PostMapping("/users/update")
	public ApiResponse<UserView> updateUser(@Valid @RequestBody AdminUpdateUserRequest request) {
		return ApiResponse.ok(userService.adminUpdateUser(request));
	}

	@PostMapping("/users/reset-password")
	public ApiResponse<Void> resetPassword(@Valid @RequestBody AdminResetPasswordRequest request) {
		userService.adminResetPassword(request);
		return ApiResponse.ok(null);
	}

	@DeleteMapping("/users/{userId}")
	public ApiResponse<Void> deleteUser(@PathVariable Long userId, @RequestParam Long adminId) {
		userService.adminDeleteUser(adminId, userId);
		return ApiResponse.ok(null);
	}

	@GetMapping("/stats")
	public ApiResponse<AdminStatsResponse> stats(@RequestParam Long adminId) {
		return ApiResponse.ok(adminStatsService.getStats(adminId));
	}
}
