package com.example.controller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.ErrorResponse;
import com.example.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/fs")
public class UserController {
	private final UserService userService ;
	
	@GetMapping("/users/me/{id}")
	ResponseEntity<?> getProfile(@PathVariable Long id){
		try {
			return ResponseEntity.ok(userService.getProfile(id));
		}
		catch(RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse(LocalDateTime.now(), e.getMessage()));
		}
	}
}
