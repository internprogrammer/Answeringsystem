package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.QuestionDiscussion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionDiscussionRepository extends JpaRepository<QuestionDiscussion, Long> {
	List<QuestionDiscussion> findByQuestionIdOrderByCreatedAtDesc(Long questionId);
}
