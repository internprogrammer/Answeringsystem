package com.answersystem.answeringsystem.controller;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
public class UploadController {

	@GetMapping("/uploads/{filename:.+}")
	public ResponseEntity<Resource> view(@PathVariable String filename) {
		Path uploadDir = Paths.get("uploads");
		Path file = uploadDir.resolve(filename).normalize();
		if (!file.startsWith(uploadDir)) {
			throw new ResponseStatusException(BAD_REQUEST, "Invalid file path");
		}
		if (!Files.exists(file)) {
			throw new ResponseStatusException(NOT_FOUND, "File not found");
		}
		try {
			Resource resource = new UrlResource(file.toUri());
			String contentType = Files.probeContentType(file);
			MediaType mediaType = contentType == null
				? MediaType.APPLICATION_OCTET_STREAM
				: MediaType.parseMediaType(contentType);
			return ResponseEntity.ok().contentType(mediaType).body(resource);
		} catch (IOException ex) {
			throw new ResponseStatusException(BAD_REQUEST, "File read failed");
		}
	}
}
