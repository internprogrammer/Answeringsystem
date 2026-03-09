package com.answersystem.answeringsystem.dto;

import com.answersystem.answeringsystem.entity.TestType;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * 提交测试请求。
 */
public class TestSubmitRequest {
	@NotNull(message = "用户不能为空")
	private Long userId;

	@NotNull(message = "测试类型不能为空")
	private TestType testType;

	@NotNull(message = "用时不能为空")
	private Integer durationSeconds;

	@NotNull(message = "答案不能为空")
	private List<AnswerItem> answers;

	private List<String> categories;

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

	public Integer getDurationSeconds() {
		return durationSeconds;
	}

	public void setDurationSeconds(Integer durationSeconds) {
		this.durationSeconds = durationSeconds;
	}

	public List<AnswerItem> getAnswers() {
		return answers;
	}

	public void setAnswers(List<AnswerItem> answers) {
		this.answers = answers;
	}

	public List<String> getCategories() {
		return categories;
	}

	public void setCategories(List<String> categories) {
		this.categories = categories;
	}
}
