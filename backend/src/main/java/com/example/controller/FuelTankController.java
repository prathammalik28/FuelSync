package com.example.controller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.customException.PetrolPumpExists;
import com.example.dto.common.ErrorResponse;
import com.example.entities.enums.FuelType;
import com.example.service.FuelTankService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("fuel-tanks")
@RequiredArgsConstructor
public class FuelTankController {
	private final FuelTankService fuelTankService;

	@GetMapping("{pumpId}/fuel-availabilty")
	public ResponseEntity<?> getFuelAvailabity(@PathVariable Long pumpId) {
		try {
			return ResponseEntity.ok(fuelTankService.getFuelAvailabity(pumpId));
		} catch (PetrolPumpExists ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ErrorResponse(LocalDateTime.now(), ex.getMessage()));
		}
	}
	
	@PutMapping("{fuelType}/{price}/price-update")
	public ResponseEntity<?> updateFuelPrice(@PathVariable FuelType fuelType, @PathVariable Double price) {
		try {
			return ResponseEntity.ok(fuelTankService.updateFuelPrice(fuelType, price));
		} catch (PetrolPumpExists ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ErrorResponse(LocalDateTime.now(), ex.getMessage()));
		}
	}

}
