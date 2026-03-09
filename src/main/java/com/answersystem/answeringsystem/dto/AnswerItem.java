package com.answersystem.answeringsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 答题项。
 */
public class AnswerItem {
	@NotNull(message = "题目不能为空")
	private Long questionId;

	@NotBlank(message = "答案不能为空")
	private String answer;

	public Long getQuestionId() {
		return questionId;
	}

	public void setQuestionId(Long questionId) {
		this.questionId = questionId;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}
}
