package com.answersystem.answeringsystem.dto;

import com.answersystem.answeringsystem.entity.FavoriteType;
import jakarta.validation.constraints.NotNull;

/**
 * 收藏请求。
 */
public class FavoriteRequest {
	@NotNull(message = "用户不能为空")
	private Long userId;

	@NotNull(message = "收藏类型不能为空")
	private FavoriteType favoriteType;

	@NotNull(message = "目标不能为空")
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
