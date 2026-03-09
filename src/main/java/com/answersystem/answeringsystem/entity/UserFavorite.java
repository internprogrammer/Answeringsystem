package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 收藏信息。
 */
@Entity
@Table(name = "user_favorite")
public class UserFavorite extends BaseEntity {

	@Column(nullable = false)
	private Long userId;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 16)
	private FavoriteType favoriteType;

	@Column(nullable = false)
	private Long targetId;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public FavoriteType getFavoriteType() {
		return favoriteType;
	}

	public void setFavoriteType(FavoriteType favoriteType) {
		this.favoriteType = favoriteType;
	}

	public Long getTargetId() {
		return targetId;
	}

	public void setTargetId(Long targetId) {
		this.targetId = targetId;
	}
}
