package com.answersystem.answeringsystem.entity;

import jakarta.persistence.*;

/**
 * 用户信息（学生/管理员）。
 */
@Entity
@Table(name = "sys_user")
public class User extends BaseEntity {

	@Column(nullable = false, unique = true, length = 32)
	private String studentNo;

	@Column(nullable = false, length = 32)
	private String username;

	@Column(nullable = false, length = 255)
	private String passwordHash;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 16)
	private UserRole role = UserRole.STUDENT;

	@Column(length = 64)
	private String college;

	@Column(length = 64)
	private String clazz;

	@Column(length = 255)
	private String avatarUrl;

	@Column(nullable = false)
	private int points = 0;

	public String getStudentNo() {
		return studentNo;
	}

	public void setStudentNo(String studentNo) {
		this.studentNo = studentNo;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public UserRole getRole() {
		return role;
	}

	public void setRole(UserRole role) {
		this.role = role;
	}

	public String getCollege() {
		return college;
	}

	public void setCollege(String college) {
		this.college = college;
	}

	public String getClazz() {
		return clazz;
	}

	public void setClazz(String clazz) {
		this.clazz = clazz;
	}

	public int getPoints() {
		return points;
	}

	public void setPoints(int points) {
		this.points = points;
	}

	public String getAvatarUrl() {
		return avatarUrl;
	}

	public void setAvatarUrl(String avatarUrl) {
		this.avatarUrl = avatarUrl;
	}
}
