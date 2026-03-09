package com.answersystem.answeringsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 题目讨论请求。
 */
public class QuestionDiscussionRequest {
	@NotNull(message = "用户不能为空")
	private Long userId;

	@NotNull(message = "题目不能为空")
	private Long questionId;

	@NotBlank(message = "内容不能为空")
	private String content;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getQuestionId() {
		return questionId;
	}

	public void setQuestionId(Long questionId) {
		this.questionId = questionId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}
}
