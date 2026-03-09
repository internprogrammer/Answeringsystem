package com.answersystem.answeringsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 修改密码请求。
 */
public class UpdatePasswordRequest {
	@NotNull(message = "用户不能为空")
	private Long userId;

	@NotBlank(message = "旧密码不能为空")
	@Size(min = 6, max = 32, message = "旧密码长度需为6-32位")
	private String oldPassword;

	@NotBlank(message = "新密码不能为空")
	@Size(min = 6, max = 32, message = "新密码长度需为6-32位")
	private String newPassword;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getOldPassword() {
		return oldPassword;
	}

	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
	}

	public String getNewPassword() {
		return newPassword;
	}

	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}
}
