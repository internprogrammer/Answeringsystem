package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 社区求助/讨论帖子。
 */
@Entity
@Table(name = "community_post")
public class CommunityPost extends BaseEntity {

	@Column(nullable = false)
	private Long userId;

	@Lob
	@Column(nullable = false)
	private String content;

	@Column(length = 255)
	private String imageUrl;

	@Column(nullable = false)
	private boolean resolved = false;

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

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public boolean isResolved() {
		return resolved;
	}

	public void setResolved(boolean resolved) {
		this.resolved = resolved;
	}
}
