package com.answersystem.answeringsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 预警通知请求。
 */
public class AlertRequest {
	@NotNull(message = "管理员不能为空")
	private Long adminId;

	@NotBlank(message = "标题不能为空")
	private String title;

	@NotBlank(message = "内容不能为空")
	private String content;

	private boolean active = true;

	public Long getAdminId() {
		return adminId;
	}

	public void setAdminId(Long adminId) {
		this.adminId = adminId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}
}
