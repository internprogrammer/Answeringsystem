package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 测试记录明细。
 */
@Entity
@Table(name = "test_record_item")
public class TestRecordItem extends BaseEntity {

	@Column(nullable = false)
	private Long recordId;

	@Column(nullable = false)
	private Long questionId;

	@Column(nullable = false, length = 1)
	private String userAnswer;

	@Column(nullable = false)
	private boolean correct;

	public Long getRecordId() {
		return recordId;
	}

	public void setRecordId(Long recordId) {
		this.recordId = recordId;
	}

	public Long getQuestionId() {
		return questionId;
	}

	public void setQuestionId(Long questionId) {
		this.questionId = questionId;
	}

	public String getUserAnswer() {
		return userAnswer;
	}

	public void setUserAnswer(String userAnswer) {
		this.userAnswer = userAnswer;
	}

	public boolean isCorrect() {
		return correct;
	}

	public void setCorrect(boolean correct) {
		this.correct = correct;
	}
}
