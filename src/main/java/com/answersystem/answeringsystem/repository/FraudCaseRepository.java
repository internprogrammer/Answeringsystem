package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.FraudCase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FraudCaseRepository extends JpaRepository<FraudCase, Long> {
	List<FraudCase> findByFraudTypeOrderByCreatedAtDesc(String fraudType);

	List<FraudCase> findAllByOrderByCreatedAtDesc();
}
