package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.TestRecord;
import com.answersystem.answeringsystem.entity.TestType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestRecordRepository extends JpaRepository<TestRecord, Long> {
	long countByTestType(TestType testType);

	List<TestRecord> findByUserIdOrderByCreatedAtDesc(Long userId);
}
