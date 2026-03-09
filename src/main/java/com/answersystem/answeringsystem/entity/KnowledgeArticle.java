package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 反诈知识文章。
 */
@Entity
@Table(name = "knowledge_article")
public class KnowledgeArticle extends BaseEntity {

	@Column(nullable = false, length = 128)
	private String title;

	@Column(nullable = false, length = 64)
	private String category;

	@Lob
	@Column(nullable = false)
	private String content;

	@Column(length = 255)
	private String imageUrl;

	@Column(length = 128)
	private String tags;

	@Column(nullable = false)
	private long viewCount = 0;

	@Column(nullable = false)
	private boolean published = true;

	@Column(nullable = false)
	private Long createdBy;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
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

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public String getTags() {
		return tags;
	}

	public void setTags(String tags) {
		this.tags = tags;
	}

	public long getViewCount() {
		return viewCount;
	}

	public void setViewCount(long viewCount) {
		this.viewCount = viewCount;
	}

	public boolean isPublished() {
		return published;
	}

	public void setPublished(boolean published) {
		this.published = published;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}
}
