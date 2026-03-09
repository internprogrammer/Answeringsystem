package com.answersystem.answeringsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 社区评论请求。
 */
public class CommunityCommentRequest {
	@NotNull(message = "用户不能为空")
	private Long userId;

	@NotNull(message = "帖子不能为空")
	private Long postId;

	@NotBlank(message = "内容不能为空")
	private String content;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getPostId() {
		return postId;
	}

	public void setPostId(Long postId) {
		this.postId = postId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}
}
