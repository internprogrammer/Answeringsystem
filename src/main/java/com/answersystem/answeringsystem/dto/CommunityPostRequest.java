package com.answersystem.answeringsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 社区发帖请求。
 */
public class CommunityPostRequest {
	@NotNull(message = "用户不能为空")
	private Long userId;

	@NotBlank(message = "内容不能为空")
	private String content;

	private String imageUrl;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
}
