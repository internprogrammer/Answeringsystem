package com.answersystem.answeringsystem.controller;

import com.answersystem.answeringsystem.common.ApiResponse;
import com.answersystem.answeringsystem.dto.ArticleRequest;
import com.answersystem.answeringsystem.entity.KnowledgeArticle;
import com.answersystem.answeringsystem.service.ArticleService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 反诈知识文章接口。
 */
@RestController
@RequestMapping("/api/articles")
public class ArticleController {
	private final ArticleService articleService;

	public ArticleController(ArticleService articleService) {
		this.articleService = articleService;
	}

	@GetMapping
	public ApiResponse<List<KnowledgeArticle>> list(@RequestParam(required = false) String category) {
		return ApiResponse.ok(articleService.list(category));
	}

	@GetMapping("/{id}")
	public ApiResponse<KnowledgeArticle> detail(@PathVariable Long id) {
		return ApiResponse.ok(articleService.detail(id));
	}

	@PostMapping
	public ApiResponse<KnowledgeArticle> create(@Valid @RequestBody ArticleRequest request) {
		return ApiResponse.ok(articleService.create(request));
	}

	@PutMapping("/{id}")
	public ApiResponse<KnowledgeArticle> update(@PathVariable Long id, @Valid @RequestBody ArticleRequest request) {
		return ApiResponse.ok(articleService.update(id, request));
	}

	@DeleteMapping("/{id}")
	public ApiResponse<Void> delete(@PathVariable Long id, @RequestParam Long adminId) {
		articleService.delete(id, adminId);
		return ApiResponse.ok(null);
	}
}
