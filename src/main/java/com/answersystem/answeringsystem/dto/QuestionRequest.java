package com.answersystem.answeringsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 题库请求。
 */
public class QuestionRequest {
	@NotNull(message = "管理员不能为空")
	private Long adminId;

	@NotBlank(message = "分类不能为空")
	private String category;

	@NotBlank(message = "题目不能为空")
	private String content;

	@NotBlank(message = "选项A不能为空")
	private String optionA;

	@NotBlank(message = "选项B不能为空")
	private String optionB;

	@NotBlank(message = "选项C不能为空")
	private String optionC;

	@NotBlank(message = "选项D不能为空")
	private String optionD;

	@NotBlank(message = "正确答案不能为空")
	private String correctOption;

	@NotBlank(message = "解析不能为空")
	private String analysis;

	private boolean published = true;

	public Long getAdminId() {
		return adminId;
	}

	public void setAdminId(Long adminId) {
		this.adminId = adminId;
	}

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

	public boolean isPublished() {
		return published;
	}

	public void setPublished(boolean published) {
		this.published = published;
	}
}
