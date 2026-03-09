package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 真实案例（已脱敏）。
 */
@Entity
@Table(name = "fraud_case")
public class FraudCase extends BaseEntity {

	@Column(nullable = false, length = 128)
	private String title;

	@Column(length = 255)
	private String imageUrl;

	@Column(nullable = false, length = 64)
	private String fraudType;

	@Lob
	@Column(nullable = false)
	private String description;

	@Lob
	@Column(nullable = false)
	private String method;

	@Lob
	@Column(nullable = false)
	private String process;

	@Lob
	@Column(nullable = false)
	private String prevention;

	@Column(length = 128)
	private String source;

	@Column(nullable = false)
	private long viewCount = 0;

	@Column(nullable = false)
	private Long createdBy;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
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

	public long getViewCount() {
		return viewCount;
	}

	public void setViewCount(long viewCount) {
		this.viewCount = viewCount;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}
}
