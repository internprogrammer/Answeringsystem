package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.TestQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TestQuestionRepository extends JpaRepository<TestQuestion, Long> {

	@Query(value = "select * from test_question where published = true order by rand() limit :size", nativeQuery = true)
	List<TestQuestion> findRandomQuestions(@Param("size") int size);

	@Query(value = "select * from test_question where published = true and category in (:categories) order by rand() limit :size", nativeQuery = true)
	List<TestQuestion> findRandomQuestionsByCategories(@Param("categories") List<String> categories, @Param("size") int size);
}
