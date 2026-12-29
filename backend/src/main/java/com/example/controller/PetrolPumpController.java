package com.example.controller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.common.ErrorResponse;
import com.example.service.PetrolPumpService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pumps")
public class PetrolPumpController {
	private final PetrolPumpService petrolPumpService;

	@GetMapping()
	ResponseEntity<?> getAllPump() {
		try {
			return ResponseEntity.ok(petrolPumpService.getAllPumps());
		} catch (RuntimeException ex) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ErrorResponse(LocalDateTime.now(), ex.getMessage()));
		}
	}
}
