package com.answersystem.answeringsystem.dto;

import com.answersystem.answeringsystem.entity.RiskLevel;
import com.answersystem.answeringsystem.entity.RiskStatus;
import jakarta.validation.constraints.NotNull;

/**
 * 风险审核请求。
 */
public class RiskReviewRequest {
	@NotNull(message = "管理员不能为空")
	private Long adminId;

	@NotNull(message = "状态不能为空")
	private RiskStatus status;

	@NotNull(message = "风险等级不能为空")
	private RiskLevel riskLevel;

	private String adminRemark;

	public Long getAdminId() {
		return adminId;
	}

	public void setAdminId(Long adminId) {
		this.adminId = adminId;
	}

	public RiskStatus getStatus() {
		return status;
	}

	public void setStatus(RiskStatus status) {
		this.status = status;
	}

	public RiskLevel getRiskLevel() {
		return riskLevel;
	}

	public void setRiskLevel(RiskLevel riskLevel) {
		this.riskLevel = riskLevel;
	}

	public String getAdminRemark() {
		return adminRemark;
	}

	public void setAdminRemark(String adminRemark) {
		this.adminRemark = adminRemark;
	}
}
