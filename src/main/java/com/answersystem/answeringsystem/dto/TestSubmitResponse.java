package com.answersystem.answeringsystem.dto;

import java.util.List;

/**
 * 提交测试响应。
 */
public class TestSubmitResponse {
	private int score;
	private int totalQuestions;
	private int rank;
	private int points;
	private List<WrongQuestionView> wrongQuestions;

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public int getTotalQuestions() {
		return totalQuestions;
	}

	public void setTotalQuestions(int totalQuestions) {
		this.totalQuestions = totalQuestions;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public int getPoints() {
		return points;
	}

	public void setPoints(int points) {
		this.points = points;
	}

	public List<WrongQuestionView> getWrongQuestions() {
		return wrongQuestions;
	}

	public void setWrongQuestions(List<WrongQuestionView> wrongQuestions) {
		this.wrongQuestions = wrongQuestions;
	}
}
