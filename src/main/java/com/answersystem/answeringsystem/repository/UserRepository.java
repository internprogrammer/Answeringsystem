package com.answersystem.answeringsystem.repository;

import com.answersystem.answeringsystem.entity.User;
import com.answersystem.answeringsystem.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByStudentNo(String studentNo);

	long countByRole(UserRole role);

	List<User> findTop15ByOrderByPointsDesc();

	List<User> findTop15ByRoleOrderByPointsDesc(UserRole role);

	long countByPointsGreaterThan(int points);
}
