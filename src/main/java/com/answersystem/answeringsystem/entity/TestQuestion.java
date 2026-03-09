package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 测试题库。
 */
@Entity
@Table(name = "test_question")
public class TestQuestion extends BaseEntity {

	@Column(nullable = false, length = 64)
	private String category;

	@Lob
	@Column(nullable = false)
	private String content;

	@Column(nullable = false, length = 255)
	private String optionA;

	@Column(nullable = false, length = 255)
	private String optionB;

	@Column(nullable = false, length = 255)
	private String optionC;

	@Column(nullable = false, length = 255)
	private String optionD;

	@Column(nullable = false, length = 1)
	private String correctOption;

	@Lob
	@Column(nullable = false)
	private String analysis;

	@Column(nullable = false)
	private long totalAttempts = 0;

	@Column(nullable = false)
	private long wrongAttempts = 0;

	@Column(nullable = false)
	private long discussionCount = 0;

	@Column(nullable = false)
	private Long createdBy;

	@Column(nullable = false)
	private boolean published = true;

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getOptionA() {
		return optionA;
	}

	public void setOptionA(String optionA) {
		this.optionA = optionA;
	}

	public String getOptionB() {
		return optionB;
	}

	public void setOptionB(String optionB) {
		this.optionB = optionB;
	}

	public String getOptionC() {
		return optionC;
	}

	public void setOptionC(String optionC) {
		this.optionC = optionC;
	}

	public String getOptionD() {
		return optionD;
	}

	public void setOptionD(String optionD) {
		this.optionD = optionD;
	}

	public String getCorrectOption() {
		return correctOption;
	}

	public void setCorrectOption(String correctOption) {
		this.correctOption = correctOption;
	}

	public String getAnalysis() {
		return analysis;
	}

	public void setAnalysis(String analysis) {
		this.analysis = analysis;
	}

	public long getTotalAttempts() {
		return totalAttempts;
	}

	public void setTotalAttempts(long totalAttempts) {
		this.totalAttempts = totalAttempts;
	}

	public long getWrongAttempts() {
		return wrongAttempts;
	}

	public void setWrongAttempts(long wrongAttempts) {
		this.wrongAttempts = wrongAttempts;
	}

	public long getDiscussionCount() {
		return discussionCount;
	}

	public void setDiscussionCount(long discussionCount) {
		this.discussionCount = discussionCount;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public boolean isPublished() {
		return published;
	}

	public void setPublished(boolean published) {
		this.published = published;
	}
}
