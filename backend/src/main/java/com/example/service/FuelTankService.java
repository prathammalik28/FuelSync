package com.example.service;

import java.util.List;

import com.example.dto.FuelTank.FuelTankResponse;
import com.example.entities.enums.FuelType;

public interface FuelTankService {

	public List<FuelTankResponse> getFuelAvailabity(Long pumpId);

	public String updateFuelPrice(FuelType fuelType, Double price);

}
