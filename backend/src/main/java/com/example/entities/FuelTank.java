package com.example.entities;

import com.example.entities.enums.FuelType;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "fuelTankId"))
public class FuelTank extends BaseEntity {
	@Enumerated(EnumType.STRING)
	private FuelType fuelType;
	private Double capacity;
	private Double presentStock;
	private Double thresholdStock;
	private Double price;
	@ManyToOne
	@JoinColumn(name = "pump_id", nullable = false)
	private PetrolPump pump;
}
