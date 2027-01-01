package com.example.controller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.customException.DeletionException;
import com.example.customException.NotRegisteredException;
import com.example.dto.common.ErrorResponse;
import com.example.dto.petrolPump.NewPetrolPump;
import com.example.dto.petrolPump.UpdatePetrolPump;
import com.example.service.PetrolPumpService;

import jakarta.validation.Valid;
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

	@GetMapping("/{id}")
	ResponseEntity<?> getPumpBy(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(petrolPumpService.getPumpBy(id));
		} catch (RuntimeException ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ErrorResponse(LocalDateTime.now(), ex.getMessage()));
		}
	}

	@PostMapping("/new-pump")
	ResponseEntity<?> addNewPump(@Valid @RequestBody NewPetrolPump newPetrolPump) {
		try {
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(petrolPumpService.addNewPump(newPetrolPump));
		} catch (NotRegisteredException ex) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ErrorResponse(LocalDateTime.now(), ex.getMessage()));
		}
	}

	@DeleteMapping("/{id}")
	ResponseEntity<?> removeById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(petrolPumpService.deleteById(id));
		} catch (DeletionException ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ErrorResponse(LocalDateTime.now(), ex.getMessage()));
		}
	}
	
	@PutMapping("/{update}/{id}")
	ResponseEntity<?> updateById(@RequestBody UpdatePetrolPump updatedPump , @PathVariable Long id) {
		try {
			return ResponseEntity.ok(petrolPumpService.updateById(updatedPump , id));
		} catch (DeletionException ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ErrorResponse(LocalDateTime.now(), ex.getMessage()));
		}
	}

}
