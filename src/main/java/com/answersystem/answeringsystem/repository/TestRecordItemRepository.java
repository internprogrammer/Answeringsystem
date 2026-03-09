package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.TestRecordItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestRecordItemRepository extends JpaRepository<TestRecordItem, Long> {
	List<TestRecordItem> findByRecordId(Long recordId);

	List<TestRecordItem> findByRecordIdAndCorrectFalse(Long recordId);
}
