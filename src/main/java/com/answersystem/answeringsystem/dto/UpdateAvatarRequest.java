package com.answersystem.answeringsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 更新头像请求。
 */
public class UpdateAvatarRequest {
	@NotNull(message = "用户不能为空")
	private Long userId;

	@NotBlank(message = "头像地址不能为空")
	@Size(max = 255, message = "头像地址过长")
	private String avatarUrl;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getAvatarUrl() {
		return avatarUrl;
	}

	public void setAvatarUrl(String avatarUrl) {
		this.avatarUrl = avatarUrl;
	}
}
