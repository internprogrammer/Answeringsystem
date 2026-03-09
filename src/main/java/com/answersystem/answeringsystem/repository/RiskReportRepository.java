package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.RiskReport;
import com.answersystem.answeringsystem.entity.RiskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RiskReportRepository extends JpaRepository<RiskReport, Long> {
	List<RiskReport> findByStatusOrderByCreatedAtDesc(RiskStatus status);

	List<RiskReport> findAllByOrderByCreatedAtDesc();

	List<RiskReport> findByUserIdOrderByCreatedAtDesc(Long userId);
}
