package com.answersystem.answeringsystem.controller;

import com.answersystem.answeringsystem.common.ApiResponse;
import com.answersystem.answeringsystem.dto.CommunityCommentRequest;
import com.answersystem.answeringsystem.dto.CommunityPostRequest;
import com.answersystem.answeringsystem.entity.CommunityComment;
import com.answersystem.answeringsystem.entity.CommunityPost;
import com.answersystem.answeringsystem.service.CommunityService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 社区模块接口。
 */
@RestController
@RequestMapping("/api/community")
public class CommunityController {
	private final CommunityService communityService;

	public CommunityController(CommunityService communityService) {
		this.communityService = communityService;
	}

	@PostMapping("/post")
	public ApiResponse<CommunityPost> createPost(@Valid @RequestBody CommunityPostRequest request) {
		return ApiResponse.ok(communityService.createPost(request));
	}

	@GetMapping("/posts")
	public ApiResponse<List<CommunityPost>> listPosts() {
		return ApiResponse.ok(communityService.listPosts());
	}

	@PostMapping("/comment")
	public ApiResponse<CommunityComment> addComment(@Valid @RequestBody CommunityCommentRequest request) {
		return ApiResponse.ok(communityService.addComment(request));
	}

	@GetMapping("/comments/{postId}")
	public ApiResponse<List<CommunityComment>> listComments(@PathVariable Long postId) {
		return ApiResponse.ok(communityService.listComments(postId));
	}
}
