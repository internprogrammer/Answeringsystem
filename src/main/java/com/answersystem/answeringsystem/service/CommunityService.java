package com.answersystem.answeringsystem.service;

import com.answersystem.answeringsystem.common.ServiceException;
import com.answersystem.answeringsystem.dto.CommunityCommentRequest;
import com.answersystem.answeringsystem.dto.CommunityPostRequest;
import com.answersystem.answeringsystem.entity.CommunityComment;
import com.answersystem.answeringsystem.entity.CommunityPost;
import com.answersystem.answeringsystem.repository.CommunityCommentRepository;
import com.answersystem.answeringsystem.repository.CommunityPostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 社区业务。
 */
@Service
public class CommunityService {
	private final CommunityPostRepository postRepository;
	private final CommunityCommentRepository commentRepository;
	private final UserService userService;

	public CommunityService(CommunityPostRepository postRepository,
							CommunityCommentRepository commentRepository,
							UserService userService) {
		this.postRepository = postRepository;
		this.commentRepository = commentRepository;
		this.userService = userService;
	}

	@Transactional
	public CommunityPost createPost(CommunityPostRequest request) {
		userService.getUserOrThrow(request.getUserId());
		CommunityPost post = new CommunityPost();
		post.setUserId(request.getUserId());
		post.setContent(request.getContent());
		post.setImageUrl(request.getImageUrl());
		return postRepository.save(post);
	}

	public List<CommunityPost> listPosts() {
		return postRepository.findAllByOrderByCreatedAtDesc();
	}

	@Transactional
	public CommunityComment addComment(CommunityCommentRequest request) {
		userService.getUserOrThrow(request.getUserId());
		postRepository.findById(request.getPostId())
			.orElseThrow(() -> new ServiceException("帖子不存在"));
		CommunityComment comment = new CommunityComment();
		comment.setPostId(request.getPostId());
		comment.setUserId(request.getUserId());
		comment.setContent(request.getContent());
		return commentRepository.save(comment);
	}

	public List<CommunityComment> listComments(Long postId) {
		return commentRepository.findByPostIdOrderByCreatedAtDesc(postId);
	}
}
