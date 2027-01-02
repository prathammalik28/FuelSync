package com.example.service;

import java.util.List;

import com.example.dto.petrolPump.NewPetrolPump;
import com.example.dto.petrolPump.PetrolPumpResponse;
import com.example.dto.petrolPump.UpdatePetrolPump;

public interface PetrolPumpService {

	List<PetrolPumpResponse> getAllPumps();

	String deleteById(Long id);

	PetrolPumpResponse addNewPump(NewPetrolPump newPetrolPump);

	PetrolPumpResponse getPumpBy(Long id);

	PetrolPumpResponse updateById(UpdatePetrolPump updatedPump, Long id);

}
