package com.answersystem.answeringsystem.dto;

import com.answersystem.answeringsystem.entity.TestType;

import java.util.List;

/**
 * 开始测试响应。
 */
public class TestStartResponse {
	private TestType testType;
	private int timeLimitSeconds;
	private List<TestQuestionView> questions;

	public TestType getTestType() {
		return testType;
	}

	public void setTestType(TestType testType) {
		this.testType = testType;
	}

	public int getTimeLimitSeconds() {
		return timeLimitSeconds;
	}

	public void setTimeLimitSeconds(int timeLimitSeconds) {
		this.timeLimitSeconds = timeLimitSeconds;
	}

	public List<TestQuestionView> getQuestions() {
		return questions;
	}

	public void setQuestions(List<TestQuestionView> questions) {
		this.questions = questions;
	}
}
