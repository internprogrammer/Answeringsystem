package com.answersystem.answeringsystem.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

/**
 * 系统自定义配置。
 */
@ConfigurationProperties(prefix = "app")
public class AppProperties {
	private final Test test = new Test();
	private final Risk risk = new Risk();
	private final Register register = new Register();

	public Test getTest() {
		return test;
	}

	public Risk getRisk() {
		return risk;
	}

	public Register getRegister() {
		return register;
	}

	public static class Test {
		private int randomSize = 10;
		private int timedSize = 10;
		private int timedSeconds = 900;
		private int personalizedSize = 10;

		public int getRandomSize() {
			return randomSize;
		}

		public void setRandomSize(int randomSize) {
			this.randomSize = randomSize;
		}

		public int getTimedSize() {
			return timedSize;
		}

		public void setTimedSize(int timedSize) {
			this.timedSize = timedSize;
		}

		public int getTimedSeconds() {
			return timedSeconds;
		}

		public void setTimedSeconds(int timedSeconds) {
			this.timedSeconds = timedSeconds;
		}

		public int getPersonalizedSize() {
			return personalizedSize;
		}

		public void setPersonalizedSize(int personalizedSize) {
			this.personalizedSize = personalizedSize;
		}
	}

	public static class Risk {
		private List<String> keywords = new ArrayList<>();

		public List<String> getKeywords() {
			return keywords;
		}

		public void setKeywords(List<String> keywords) {
			this.keywords = keywords;
		}
	}

	public static class Register {
		private String captcha = "1234";

		public String getCaptcha() {
			return captcha;
		}

		public void setCaptcha(String captcha) {
			this.captcha = captcha;
		}
	}
}
