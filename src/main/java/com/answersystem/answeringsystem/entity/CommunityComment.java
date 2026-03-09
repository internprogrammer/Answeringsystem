package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 社区评论。
 */
@Entity
@Table(name = "community_comment")
public class CommunityComment extends BaseEntity {

	@Column(nullable = false)
	private Long postId;

	@Column(nullable = false)
	private Long userId;

	@Lob
	@Column(nullable = false)
	private String content;

	public Long getPostId() {
		return postId;
	}

	public void setPostId(Long postId) {
		this.postId = postId;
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
