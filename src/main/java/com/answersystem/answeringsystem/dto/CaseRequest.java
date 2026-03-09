package com.answersystem.answeringsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 案例请求。
 */
public class CaseRequest {
	@NotNull(message = "管理员不能为空")
	private Long adminId;

	@NotBlank(message = "标题不能为空")
	private String title;

	@NotBlank(message = "诈骗类型不能为空")
	private String fraudType;

	@NotBlank(message = "案情描述不能为空")
	private String description;

	@Size(max = 255, message = "图片地址过长")
	private String imageUrl;

	@NotBlank(message = "诈骗手段不能为空")
	private String method;

	@NotBlank(message = "被骗经过不能为空")
	private String process;

	@NotBlank(message = "防范要点不能为空")
	private String prevention;

	private String source;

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

	public String getFraudType() {
		return fraudType;
	}

	public void setFraudType(String fraudType) {
		this.fraudType = fraudType;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public String getProcess() {
		return process;
	}

	public void setProcess(String process) {
		this.process = process;
	}

	public String getPrevention() {
		return prevention;
	}

	public void setPrevention(String prevention) {
		this.prevention = prevention;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}
}
