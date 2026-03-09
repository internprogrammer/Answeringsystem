package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 案例评论。
 */
@Entity
@Table(name = "fraud_case_comment")
public class FraudCaseComment extends BaseEntity {

	@Column(nullable = false)
	private Long caseId;

	@Column(nullable = false)
	private Long userId;

	@Lob
	@Column(nullable = false)
	private String content;

	public Long getCaseId() {
		return caseId;
	}

	public void setCaseId(Long caseId) {
		this.caseId = caseId;
	}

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
}
