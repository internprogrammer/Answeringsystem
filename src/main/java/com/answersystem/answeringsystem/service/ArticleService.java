package com.answersystem.answeringsystem.service;

import com.answersystem.answeringsystem.common.ServiceException;
import com.answersystem.answeringsystem.dto.ArticleRequest;
import com.answersystem.answeringsystem.entity.KnowledgeArticle;
import com.answersystem.answeringsystem.repository.KnowledgeArticleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 知识文章业务。
 */
@Service
public class ArticleService {
	private final KnowledgeArticleRepository articleRepository;
	private final UserService userService;

	public ArticleService(KnowledgeArticleRepository articleRepository, UserService userService) {
		this.articleRepository = articleRepository;
		this.userService = userService;
	}

	public List<KnowledgeArticle> list(String category) {
		if (category == null || category.isBlank()) {
			return articleRepository.findByPublishedTrueOrderByCreatedAtDesc();
		}
		return articleRepository.findByCategoryAndPublishedTrueOrderByCreatedAtDesc(category);
	}

	@Transactional
	public KnowledgeArticle detail(Long id) {
		KnowledgeArticle article = articleRepository.findById(id)
			.orElseThrow(() -> new ServiceException("文章不存在"));
		article.setViewCount(article.getViewCount() + 1);
		return articleRepository.save(article);
	}

	@Transactional
	public KnowledgeArticle create(ArticleRequest request) {
		userService.requireAdmin(request.getAdminId());
		KnowledgeArticle article = new KnowledgeArticle();
		article.setTitle(request.getTitle());
		article.setCategory(request.getCategory());
		article.setContent(request.getContent());
		article.setImageUrl(request.getImageUrl());
		article.setTags(request.getTags());
		article.setPublished(request.isPublished());
		article.setCreatedBy(request.getAdminId());
		return articleRepository.save(article);
	}

	@Transactional
	public KnowledgeArticle update(Long id, ArticleRequest request) {
		userService.requireAdmin(request.getAdminId());
		KnowledgeArticle article = articleRepository.findById(id)
			.orElseThrow(() -> new ServiceException("文章不存在"));
		article.setTitle(request.getTitle());
		article.setCategory(request.getCategory());
		article.setContent(request.getContent());
		article.setImageUrl(request.getImageUrl());
		article.setTags(request.getTags());
		article.setPublished(request.isPublished());
		return articleRepository.save(article);
	}

	@Transactional
	public void delete(Long id, Long adminId) {
		userService.requireAdmin(adminId);
		if (!articleRepository.existsById(id)) {
			throw new ServiceException("文章不存在");
		}
		articleRepository.deleteById(id);
	}
}
