package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.AlertRead;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlertReadRepository extends JpaRepository<AlertRead, Long> {
	Optional<AlertRead> findByAlertIdAndUserId(Long alertId, Long userId);
}
