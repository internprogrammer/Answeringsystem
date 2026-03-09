package com.answersystem.answeringsystem.service;

import com.answersystem.answeringsystem.common.ServiceException;
import com.answersystem.answeringsystem.config.AppProperties;
import com.answersystem.answeringsystem.dto.AdminResetPasswordRequest;
import com.answersystem.answeringsystem.dto.AdminUpdateUserRequest;
import com.answersystem.answeringsystem.dto.FavoriteRequest;
import com.answersystem.answeringsystem.dto.LeaderboardItem;
import com.answersystem.answeringsystem.dto.UpdateAvatarRequest;
import com.answersystem.answeringsystem.dto.UpdatePasswordRequest;
import com.answersystem.answeringsystem.dto.UpdateProfileRequest;
import com.answersystem.answeringsystem.dto.UserView;
import com.answersystem.answeringsystem.entity.*;
import com.answersystem.answeringsystem.repository.FraudCaseRepository;
import com.answersystem.answeringsystem.repository.KnowledgeArticleRepository;
import com.answersystem.answeringsystem.repository.UserFavoriteRepository;
import com.answersystem.answeringsystem.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 用户相关业务。
 */
@Service
public class UserService {
	private final UserRepository userRepository;
	private final UserFavoriteRepository userFavoriteRepository;
	private final KnowledgeArticleRepository articleRepository;
	private final FraudCaseRepository fraudCaseRepository;
	private final PasswordEncoder passwordEncoder;
	private final AppProperties appProperties;

	public UserService(UserRepository userRepository,
					   UserFavoriteRepository userFavoriteRepository,
					   KnowledgeArticleRepository articleRepository,
					   FraudCaseRepository fraudCaseRepository,
					   PasswordEncoder passwordEncoder,
					   AppProperties appProperties) {
		this.userRepository = userRepository;
		this.userFavoriteRepository = userFavoriteRepository;
		this.articleRepository = articleRepository;
		this.fraudCaseRepository = fraudCaseRepository;
		this.passwordEncoder = passwordEncoder;
		this.appProperties = appProperties;
	}

	@Transactional
	public UserView register(String studentNo, String username, String password, String captcha) {
		if (!appProperties.getRegister().getCaptcha().equals(captcha)) {
			throw new ServiceException("验证码错误");
		}
		Optional<User> existed = userRepository.findByStudentNo(studentNo);
		if (existed.isPresent()) {
			throw new ServiceException("学号已存在");
		}
		User user = new User();
		user.setStudentNo(studentNo);
		user.setUsername(username);
		user.setPasswordHash(passwordEncoder.encode(password));
		user.setRole(UserRole.STUDENT);
		User saved = userRepository.save(user);
		return toView(saved);
	}

	public UserView login(String studentNo, String password) {
		User user = userRepository.findByStudentNo(studentNo)
			.orElseThrow(() -> new ServiceException("学号或密码错误"));
		if (!passwordEncoder.matches(password, user.getPasswordHash())) {
			throw new ServiceException("学号或密码错误");
		}
		return toView(user);
	}

	@Transactional
	public UserView updateProfile(UpdateProfileRequest request) {
		User user = getUserOrThrow(request.getUserId());
		user.setUsername(request.getUsername());
		user.setCollege(request.getCollege());
		user.setClazz(request.getClazz());
		return toView(userRepository.save(user));
	}

	@Transactional
	public UserView updateAvatar(UpdateAvatarRequest request) {
		User user = getUserOrThrow(request.getUserId());
		user.setAvatarUrl(request.getAvatarUrl());
		return toView(userRepository.save(user));
	}

	@Transactional
	public void updatePassword(UpdatePasswordRequest request) {
		User user = getUserOrThrow(request.getUserId());
		if (!passwordEncoder.matches(request.getOldPassword(), user.getPasswordHash())) {
			throw new ServiceException("旧密码不正确");
		}
		if (request.getOldPassword().equals(request.getNewPassword())) {
			throw new ServiceException("新密码不能与旧密码相同");
		}
		user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
		userRepository.save(user);
	}

	public UserView getProfile(Long userId) {
		return toView(getUserOrThrow(userId));
	}

	@Transactional
	public UserView adminUpdateUser(AdminUpdateUserRequest request) {
		requireAdmin(request.getAdminId());
		User user = getUserOrThrow(request.getUserId());
		user.setUsername(request.getUsername());
		user.setCollege(request.getCollege());
		user.setClazz(request.getClazz());
		return toView(userRepository.save(user));
	}

	@Transactional
	public void adminResetPassword(AdminResetPasswordRequest request) {
		requireAdmin(request.getAdminId());
		User user = getUserOrThrow(request.getUserId());
		user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
		userRepository.save(user);
	}

	@Transactional
	public void adminDeleteUser(Long adminId, Long userId) {
		requireAdmin(adminId);
		if (!userRepository.existsById(userId)) {
			throw new ServiceException("用户不存在");
		}
		userRepository.deleteById(userId);
	}

	public List<UserView> listUsers(Long adminId) {
		requireAdmin(adminId);
		return userRepository.findAll().stream()
			.map(this::toView)
			.collect(Collectors.toList());
	}

	@Transactional
	public void addFavorite(FavoriteRequest request) {
		getUserOrThrow(request.getUserId());
		if (request.getFavoriteType() == FavoriteType.ARTICLE) {
			articleRepository.findById(request.getTargetId())
				.orElseThrow(() -> new ServiceException("文章不存在"));
		} else if (request.getFavoriteType() == FavoriteType.CASE) {
			fraudCaseRepository.findById(request.getTargetId())
				.orElseThrow(() -> new ServiceException("案例不存在"));
		}
		userFavoriteRepository.findByUserIdAndFavoriteTypeAndTargetId(
			request.getUserId(), request.getFavoriteType(), request.getTargetId()
		).ifPresent(favorite -> {
			throw new ServiceException("已经收藏过了");
		});
		UserFavorite favorite = new UserFavorite();
		favorite.setUserId(request.getUserId());
		favorite.setFavoriteType(request.getFavoriteType());
		favorite.setTargetId(request.getTargetId());
		userFavoriteRepository.save(favorite);
	}

	@Transactional
	public void removeFavorite(FavoriteRequest request) {
		UserFavorite favorite = userFavoriteRepository.findByUserIdAndFavoriteTypeAndTargetId(
			request.getUserId(), request.getFavoriteType(), request.getTargetId()
		).orElseThrow(() -> new ServiceException("收藏不存在"));
		userFavoriteRepository.delete(favorite);
	}

	public List<UserFavorite> listFavorites(Long userId) {
		getUserOrThrow(userId);
		return userFavoriteRepository.findByUserId(userId);
	}

	public User requireAdmin(Long adminId) {
		User user = getUserOrThrow(adminId);
		if (user.getRole() != UserRole.ADMIN) {
			throw new ServiceException("无管理员权限");
		}
		return user;
	}

	public List<LeaderboardItem> topPoints(int size) {
		return userRepository.findTop15ByRoleOrderByPointsDesc(UserRole.STUDENT).stream()
			.limit(size)
			.map(user -> {
				LeaderboardItem item = new LeaderboardItem();
				item.setUserId(user.getId());
				item.setUsername(user.getUsername());
				item.setStudentNo(user.getStudentNo());
				item.setPoints(user.getPoints());
				return item;
			})
			.collect(Collectors.toList());
	}

	@Transactional
	public User addPoints(Long userId, int points) {
		User user = getUserOrThrow(userId);
		user.setPoints(user.getPoints() + points);
		return userRepository.save(user);
	}

	public int calculateRank(Long userId) {
		User user = getUserOrThrow(userId);
		return (int) (userRepository.countByPointsGreaterThan(user.getPoints()) + 1);
	}

	public User getUserOrThrow(Long userId) {
		return userRepository.findById(userId)
			.orElseThrow(() -> new ServiceException("用户不存在"));
	}

	public UserView toView(User user) {
		UserView view = new UserView();
		view.setId(user.getId());
		view.setStudentNo(user.getStudentNo());
		view.setUsername(user.getUsername());
		view.setRole(user.getRole());
		view.setCollege(user.getCollege());
		view.setClazz(user.getClazz());
		view.setPoints(user.getPoints());
		view.setAvatarUrl(user.getAvatarUrl());
		return view;
	}
}
