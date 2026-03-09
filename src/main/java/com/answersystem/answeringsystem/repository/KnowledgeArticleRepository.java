package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.KnowledgeArticle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KnowledgeArticleRepository extends JpaRepository<KnowledgeArticle, Long> {
	List<KnowledgeArticle> findByPublishedTrueOrderByCreatedAtDesc();

	List<KnowledgeArticle> findByCategoryAndPublishedTrueOrderByCreatedAtDesc(String category);
}
