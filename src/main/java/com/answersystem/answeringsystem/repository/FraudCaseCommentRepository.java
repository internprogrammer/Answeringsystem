package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.FraudCaseComment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FraudCaseCommentRepository extends JpaRepository<FraudCaseComment, Long> {
	List<FraudCaseComment> findByCaseIdOrderByCreatedAtDesc(Long caseId);
}
