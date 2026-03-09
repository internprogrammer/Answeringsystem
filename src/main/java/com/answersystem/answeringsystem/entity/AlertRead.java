package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 学生关闭预警通知记录。
 */
@Entity
@Table(name = "alert_read")
public class AlertRead extends BaseEntity {

	@Column(nullable = false)
	private Long alertId;

	@Column(nullable = false)
	private Long userId;

	public Long getAlertId() {
		return alertId;
	}

	public void setAlertId(Long alertId) {
		this.alertId = alertId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}
}
