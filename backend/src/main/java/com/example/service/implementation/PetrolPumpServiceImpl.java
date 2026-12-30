package com.example.service.implementation;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dto.petrolPump.PetrolPumpResponse;
import com.example.repository.PetrolPumpRepo;
import com.example.service.PetrolPumpService;
import com.example.customException.DeletionException;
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

	@Transactional
	@Override
	public String deleteById(Long id) {
		int deleted = petrolPumpRepo.deleteFromId(id);
		if(!petrolPumpRepo.existsById(id))
			throw new DeletionException("Id doesn't exits"); 
		
			return "Deleted Successfully";		
	}

}
