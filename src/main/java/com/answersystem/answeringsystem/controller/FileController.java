package com.answersystem.answeringsystem.controller;

import com.answersystem.answeringsystem.common.ApiResponse;
import com.answersystem.answeringsystem.common.ServiceException;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * 简单文件上传接口（用于截图上传）。
 */
@RestController
@RequestMapping("/api/files")
public class FileController {

	@PostMapping("/upload")
	public ApiResponse<String> upload(@RequestParam("file") MultipartFile file) {
		if (file.isEmpty()) {
			throw new ServiceException("文件不能为空");
		}
		try {
			String originalName = StringUtils.cleanPath(file.getOriginalFilename());
			String suffix = "";
			int index = originalName.lastIndexOf('.');
			if (index > 0) {
				suffix = originalName.substring(index);
			}
			String filename = UUID.randomUUID() + suffix;
			Path uploadDir = Paths.get("uploads");
			Files.createDirectories(uploadDir);
			Path target = uploadDir.resolve(filename);
			Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
			return ApiResponse.ok("/uploads/" + filename);
		} catch (IOException ex) {
			throw new ServiceException("文件上传失败，请稍后再试");
		}
	}
}
