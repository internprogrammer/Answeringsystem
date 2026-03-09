package com.answersystem.answeringsystem.dto;

import java.util.List;

/**
 * 后台统计响应。
 */
public class AdminStatsResponse {
	private long totalUsers;
	private long totalStudents;
	private long totalArticles;
	private long totalCases;
	private long totalTests;
	private List<QuestionStatView> questionStats;

	public long getTotalUsers() {
		return totalUsers;
	}

	public void setTotalUsers(long totalUsers) {
		this.totalUsers = totalUsers;
	}

	public long getTotalStudents() {
		return totalStudents;
	}

	public void setTotalStudents(long totalStudents) {
		this.totalStudents = totalStudents;
	}

	public long getTotalArticles() {
		return totalArticles;
	}

	public void setTotalArticles(long totalArticles) {
		this.totalArticles = totalArticles;
	}

	public long getTotalCases() {
		return totalCases;
	}

	public void setTotalCases(long totalCases) {
		this.totalCases = totalCases;
	}

	public long getTotalTests() {
		return totalTests;
	}

	public void setTotalTests(long totalTests) {
		this.totalTests = totalTests;
	}

	public List<QuestionStatView> getQuestionStats() {
		return questionStats;
	}

	public void setQuestionStats(List<QuestionStatView> questionStats) {
		this.questionStats = questionStats;
	}
}
