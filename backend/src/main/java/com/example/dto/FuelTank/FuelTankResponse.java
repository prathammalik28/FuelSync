package com.example.dto.FuelTank;

import com.example.entities.enums.FuelType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class FuelTankResponse {
	private FuelType fuelType;
	private Double capacity;
	private Double presentStock;
	private Double thresholdStock;
	private Double price;
}
