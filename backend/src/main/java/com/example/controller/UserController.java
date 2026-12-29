package com.example.controller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.common.ErrorResponse;
import com.example.dto.common.SuccessResponse;
import com.example.dto.user.ProfileRequest;
import com.example.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/fs")
public class UserController {
	private final UserService userService;

	@GetMapping("/users/me/{id}")
	ResponseEntity<?> getProfile(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(userService.getProfile(id));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ErrorResponse(LocalDateTime.now(), e.getMessage()));
		}
	}

	@PostMapping("/users/me/new")
	ResponseEntity<?> insertNewUser(@Valid @RequestBody ProfileRequest profileRequest) {
		try {
			userService.insertNewUser(profileRequest);
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(new SuccessResponse(LocalDateTime.now(), "Profile Created Successfully"));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ErrorResponse(LocalDateTime.now(), e.getMessage()));
		}
	}

	@GetMapping("/users")
	ResponseEntity<?> getAllUsers() {
		try {
			return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers());
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ErrorResponse(LocalDateTime.now(), e.getMessage()));
		}
	}
}
