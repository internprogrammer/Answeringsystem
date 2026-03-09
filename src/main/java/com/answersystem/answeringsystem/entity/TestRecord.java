package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 测试记录。
 */
@Entity
@Table(name = "test_record")
public class TestRecord extends BaseEntity {

	@Column(nullable = false)
	private Long userId;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 16)
	private TestType testType;

	@Column(nullable = false)
	private int totalQuestions;

	@Column(nullable = false)
	private int score;

	@Column(nullable = false)
	private int durationSeconds;

	@Column(length = 255)
	private String categories;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public TestType getTestType() {
		return testType;
	}

	public void setTestType(TestType testType) {
		this.testType = testType;
	}

	public int getTotalQuestions() {
		return totalQuestions;
	}

	public void setTotalQuestions(int totalQuestions) {
		this.totalQuestions = totalQuestions;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public int getDurationSeconds() {
		return durationSeconds;
	}

	public void setDurationSeconds(int durationSeconds) {
		this.durationSeconds = durationSeconds;
	}

	public String getCategories() {
		return categories;
	}

	public void setCategories(String categories) {
		this.categories = categories;
	}
}
