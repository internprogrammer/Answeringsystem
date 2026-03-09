package com.answersystem.answeringsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * 管理员更新用户信息请求。
 */
public class AdminUpdateUserRequest {
	@NotNull(message = "管理员不能为空")
	private Long adminId;

	@NotNull(message = "用户不能为空")
	private Long userId;

	@NotBlank(message = "用户名不能为空")
	@Size(min = 2, max = 20, message = "用户名长度需为2-20位")
	@Pattern(regexp = "^[\\u4e00-\\u9fa5A-Za-z0-9_]{2,20}$", message = "用户名仅支持中文、字母、数字和下划线")
	private String username;

	@Size(max = 64, message = "院系长度不能超过64位")
	private String college;

	@Size(max = 64, message = "班级长度不能超过64位")
	private String clazz;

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

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getCollege() {
		return college;
	}

	public void setCollege(String college) {
		this.college = college;
	}

	public String getClazz() {
		return clazz;
	}

	public void setClazz(String clazz) {
		this.clazz = clazz;
	}
}
