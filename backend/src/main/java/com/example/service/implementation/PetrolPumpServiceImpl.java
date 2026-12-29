package com.example.service.implementation;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dto.petrolPump.PetrolPumpResponse;
import com.example.repository.PetrolPumpRepo;
import com.example.service.PetrolPumpService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class PetrolPumpServiceImpl implements PetrolPumpService {
	private final PetrolPumpRepo petrolPumpRepo;
	@Override
	public List<PetrolPumpResponse> getAllPumps() {
		// TODO Auto-generated method stub
		return petrolPumpRepo.findAllPumps();
	}

}
