package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 风险检测与举报信息。
 */
@Entity
@Table(name = "risk_report")
public class RiskReport extends BaseEntity {

	@Column(nullable = false)
	private Long userId;

	@Lob
	@Column(nullable = false)
	private String content;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 16)
	private RiskLevel riskLevel = RiskLevel.LOW;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 16)
	private RiskStatus status = RiskStatus.PENDING;

	@Column(length = 255)
	private String adminRemark;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public RiskLevel getRiskLevel() {
		return riskLevel;
	}

	public void setRiskLevel(RiskLevel riskLevel) {
		this.riskLevel = riskLevel;
	}

	public RiskStatus getStatus() {
		return status;
	}

	public void setStatus(RiskStatus status) {
		this.status = status;
	}

	public String getAdminRemark() {
		return adminRemark;
	}

	public void setAdminRemark(String adminRemark) {
		this.adminRemark = adminRemark;
	}
}
