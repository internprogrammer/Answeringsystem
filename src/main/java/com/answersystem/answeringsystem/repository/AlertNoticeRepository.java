package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.AlertNotice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertNoticeRepository extends JpaRepository<AlertNotice, Long> {
	List<AlertNotice> findByActiveTrueOrderByCreatedAtDesc();
}
