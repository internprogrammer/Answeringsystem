package com.answersystem.answeringsystem.dto;

/**
 * 题目统计展示。
 */
public class QuestionStatView {
	private Long questionId;
	private String content;
	private long totalAttempts;
	private long wrongAttempts;
	private long discussionCount;

	public Long getQuestionId() {
		return questionId;
	}

	public void setQuestionId(Long questionId) {
		this.questionId = questionId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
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
}
