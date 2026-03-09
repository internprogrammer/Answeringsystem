package com.answersystem.answeringsystem.dto;

import com.answersystem.answeringsystem.entity.TestType;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * 开始测试请求。
 */
public class TestStartRequest {
	@NotNull(message = "用户不能为空")
	private Long userId;

	@NotNull(message = "测试类型不能为空")
	private TestType testType;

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

	public List<String> getCategories() {
		return categories;
	}

	public void setCategories(List<String> categories) {
		this.categories = categories;
	}
}
