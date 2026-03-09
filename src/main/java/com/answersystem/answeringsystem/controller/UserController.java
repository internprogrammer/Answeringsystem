package com.answersystem.answeringsystem.controller;

import com.answersystem.answeringsystem.common.ApiResponse;
import com.answersystem.answeringsystem.dto.FavoriteRequest;
import com.answersystem.answeringsystem.dto.UpdateAvatarRequest;
import com.answersystem.answeringsystem.dto.UpdatePasswordRequest;
import com.answersystem.answeringsystem.dto.UpdateProfileRequest;
import com.answersystem.answeringsystem.dto.LeaderboardItem;
import com.answersystem.answeringsystem.dto.UserView;
import com.answersystem.answeringsystem.entity.UserFavorite;
import com.answersystem.answeringsystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学生端用户相关接口。
 */
@RestController
@RequestMapping("/api/user")
public class UserController {
	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/{userId}")
	public ApiResponse<UserView> profile(@PathVariable Long userId) {
		return ApiResponse.ok(userService.getProfile(userId));
	}

	@PostMapping("/update-profile")
	public ApiResponse<UserView> updateProfile(@Valid @RequestBody UpdateProfileRequest request) {
		return ApiResponse.ok(userService.updateProfile(request));
	}

	@PostMapping("/update-avatar")
	public ApiResponse<UserView> updateAvatar(@Valid @RequestBody UpdateAvatarRequest request) {
		return ApiResponse.ok(userService.updateAvatar(request));
	}

	@PostMapping("/update-password")
	public ApiResponse<Void> updatePassword(@Valid @RequestBody UpdatePasswordRequest request) {
		userService.updatePassword(request);
		return ApiResponse.ok(null);
	}

	@PostMapping("/favorite")
	public ApiResponse<Void> addFavorite(@Valid @RequestBody FavoriteRequest request) {
		userService.addFavorite(request);
		return ApiResponse.ok(null);
	}

	@PostMapping("/favorite/remove")
	public ApiResponse<Void> removeFavorite(@Valid @RequestBody FavoriteRequest request) {
		userService.removeFavorite(request);
		return ApiResponse.ok(null);
	}

	@GetMapping("/{userId}/favorites")
	public ApiResponse<List<UserFavorite>> listFavorites(@PathVariable Long userId) {
		return ApiResponse.ok(userService.listFavorites(userId));
	}

	@GetMapping("/leaderboard")
	public ApiResponse<List<LeaderboardItem>> leaderboard() {
		return ApiResponse.ok(userService.topPoints(15));
	}
}
