package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.FavoriteType;
import com.answersystem.answeringsystem.entity.UserFavorite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserFavoriteRepository extends JpaRepository<UserFavorite, Long> {
	List<UserFavorite> findByUserId(Long userId);

	Optional<UserFavorite> findByUserIdAndFavoriteTypeAndTargetId(Long userId, FavoriteType favoriteType, Long targetId);
}
