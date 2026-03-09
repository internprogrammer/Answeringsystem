package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 预警通知。
 */
@Entity
@Table(name = "alert_notice")
public class AlertNotice extends BaseEntity {

	@Column(nullable = false, length = 128)
	private String title;

	@Lob
	@Column(nullable = false)
	private String content;

	@Column(nullable = false)
	private boolean active = true;

	@Column(nullable = false)
	private Long createdBy;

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

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}
}
