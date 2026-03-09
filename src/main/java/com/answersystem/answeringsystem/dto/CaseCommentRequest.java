package com.answersystem.answeringsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 案例评论请求。
 */
public class CaseCommentRequest {
	@NotNull(message = "用户不能为空")
	private Long userId;

	@NotNull(message = "案例不能为空")
	private Long caseId;

	@NotBlank(message = "评论不能为空")
	private String content;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getCaseId() {
		return caseId;
	}

	public void setCaseId(Long caseId) {
		this.caseId = caseId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}
}
