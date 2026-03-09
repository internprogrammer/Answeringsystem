package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 题目讨论区内容。
 */
@Entity
@Table(name = "question_discussion")
public class QuestionDiscussion extends BaseEntity {

	@Column(nullable = false)
	private Long questionId;

	@Column(nullable = false)
	private Long userId;

	@Lob
	@Column(nullable = false)
	private String content;

	public Long getQuestionId() {
		return questionId;
	}

	public void setQuestionId(Long questionId) {
		this.questionId = questionId;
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
