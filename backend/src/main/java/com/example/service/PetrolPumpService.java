package com.example.service;

import java.util.List;

import org.jspecify.annotations.Nullable;

import com.example.dto.petrolPump.PetrolPumpResponse;

public interface PetrolPumpService {

	List<PetrolPumpResponse> getAllPumps();

	String deleteById(Long id);

}
