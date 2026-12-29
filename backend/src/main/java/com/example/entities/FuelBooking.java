package com.example.entities;

import java.time.LocalDateTime;

import com.example.entities.enums.FuelType;
import com.example.entities.enums.Status;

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

@AttributeOverride(name = "id", column = @Column(name = "fuelBookingId"))
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FuelBooking extends BaseEntity {
	@ManyToOne
	@JoinColumn(name = "customer_id", nullable = false)
	private User customer;
	@ManyToOne
	@JoinColumn(name = "fuel_tank_id", nullable = false)
	private FuelTank fuelTank;
	private FuelType fuelType;
	private LocalDateTime slotStart;
	private LocalDateTime slotEnd;
	private Double requestedLitres;
	private Double price;
	private Double bookedAmount;
	@Enumerated(EnumType.STRING)
	private Status status;
	@Column(unique = true)
	private String qrToken;
	private LocalDateTime qrExpiry;
	private LocalDateTime qrScanedAt;

}

//2. customer (Many-to-One)
//3. tank (Many-to-One)
