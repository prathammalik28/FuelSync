package com.example.service.implementation;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.customException.PetrolPumpExists;
import com.example.dto.FuelTank.FuelTankResponse;
import com.example.entities.PetrolPump;
import com.example.entities.enums.FuelType;
import com.example.repository.FuelTankRepo;
import com.example.repository.PetrolPumpRepo;
import com.example.service.FuelTankService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)

public class FuelTankImpl implements FuelTankService {

	private final FuelTankRepo fuelTankRepo;
	private final PetrolPumpRepo petrolPumpRepo;

	@Override
	public List<FuelTankResponse> getFuelAvailabity(Long pumpId) {
		PetrolPump pump = petrolPumpRepo.findById(pumpId).orElseThrow(()-> new PetrolPumpExists("PetrolPump Doesn't Exists"));
		return fuelTankRepo.findByPump(pump);
	}

	@Override
	@Transactional
	public String updateFuelPrice(FuelType fuelType, Double price) {
		// TODO Auto-generated method stub
		int updated = fuelTankRepo.updateByFuelType(fuelType, price);
		if (updated > 0)
			return "Price Updated : " + fuelType;
		return "Price Not updated";
	}

}

