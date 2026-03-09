package com.answersystem.answeringsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 管理员重置密码请求。
 */
public class AdminResetPasswordRequest {
	@NotNull(message = "管理员不能为空")
	private Long adminId;

	@NotNull(message = "用户不能为空")
	private Long userId;

	@NotBlank(message = "新密码不能为空")
	@Size(min = 6, max = 32, message = "新密码长度需为6-32位")
	private String newPassword;

	public Long getAdminId() {
		return adminId;
	}

	public void setAdminId(Long adminId) {
		this.adminId = adminId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getNewPassword() {
		return newPassword;
	}

	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}
}
