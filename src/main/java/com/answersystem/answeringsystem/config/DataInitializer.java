package com.answersystem.answeringsystem.config;

import com.answersystem.answeringsystem.entity.User;
import com.answersystem.answeringsystem.entity.UserRole;
import com.answersystem.answeringsystem.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * 初始化默认管理员账号。
 */
@Component
public class DataInitializer implements CommandLineRunner {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public void run(String... args) {
		userRepository.findByStudentNo("admin").orElseGet(() -> {
			User admin = new User();
			admin.setStudentNo("admin");
			admin.setUsername("管理员");
			admin.setPasswordHash(passwordEncoder.encode("admin123"));
			admin.setRole(UserRole.ADMIN);
			return userRepository.save(admin);
		});
	}
}
