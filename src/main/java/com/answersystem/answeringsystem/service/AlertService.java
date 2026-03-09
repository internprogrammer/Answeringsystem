package com.answersystem.answeringsystem.service;

import com.answersystem.answeringsystem.common.ServiceException;
import com.answersystem.answeringsystem.dto.AlertRequest;
import com.answersystem.answeringsystem.entity.AlertNotice;
import com.answersystem.answeringsystem.entity.AlertRead;
import com.answersystem.answeringsystem.repository.AlertNoticeRepository;
import com.answersystem.answeringsystem.repository.AlertReadRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 预警通知业务。
 */
@Service
public class AlertService {
	private final AlertNoticeRepository noticeRepository;
	private final AlertReadRepository readRepository;
	private final UserService userService;

	public AlertService(AlertNoticeRepository noticeRepository,
						AlertReadRepository readRepository,
						UserService userService) {
		this.noticeRepository = noticeRepository;
		this.readRepository = readRepository;
		this.userService = userService;
	}

	@Transactional
	public AlertNotice publish(AlertRequest request) {
		userService.requireAdmin(request.getAdminId());
		AlertNotice notice = new AlertNotice();
		notice.setTitle(request.getTitle());
		notice.setContent(request.getContent());
		notice.setActive(request.isActive());
		notice.setCreatedBy(request.getAdminId());
		return noticeRepository.save(notice);
	}

	public List<AlertNotice> listActive() {
		return noticeRepository.findByActiveTrueOrderByCreatedAtDesc();
	}

	public AlertNotice getLatestForUser(Long userId) {
		userService.getUserOrThrow(userId);
		List<AlertNotice> notices = noticeRepository.findByActiveTrueOrderByCreatedAtDesc();
		if (notices.isEmpty()) {
			return null;
		}
		AlertNotice latest = notices.get(0);
		if (readRepository.findByAlertIdAndUserId(latest.getId(), userId).isPresent()) {
			return null;
		}
		return latest;
	}

	@Transactional
	public void closeAlert(Long alertId, Long userId) {
		userService.getUserOrThrow(userId);
		AlertNotice notice = noticeRepository.findById(alertId)
			.orElseThrow(() -> new ServiceException("预警不存在"));
		readRepository.findByAlertIdAndUserId(notice.getId(), userId)
			.orElseGet(() -> {
				AlertRead read = new AlertRead();
				read.setAlertId(notice.getId());
				read.setUserId(userId);
				return readRepository.save(read);
			});
	}
}
