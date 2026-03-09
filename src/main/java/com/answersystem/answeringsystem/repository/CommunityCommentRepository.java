package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.CommunityComment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommunityCommentRepository extends JpaRepository<CommunityComment, Long> {
	List<CommunityComment> findByPostIdOrderByCreatedAtDesc(Long postId);
}
