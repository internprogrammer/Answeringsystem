package com.answersystem.answeringsystem;

import com.answersystem.answeringsystem.config.AppProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(AppProperties.class)
public class AnsweringsystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(AnsweringsystemApplication.class, args);
	}

}
