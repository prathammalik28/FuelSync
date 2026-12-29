package com.example.entities;

import com.example.entities.enums.PaymentMode;
import com.example.entities.enums.SaleType;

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
@AttributeOverride(name = "id", column = @Column(name = "fuelSaleId"))
public class FuelSale extends BaseEntity {
	@ManyToOne
	@JoinColumn(name = "booking_id", nullable = true)
	private FuelBooking fuelBooking;
	@ManyToOne
	@JoinColumn(name = "tank_id", nullable = false)
	private FuelTank fuelTank;
	@ManyToOne
	@JoinColumn(name = "salesperson_id", nullable = false)
	private User salesperson;
	@Enumerated(EnumType.STRING)
	private SaleType saleType;
	private String vehicleNumber;
	private Double quantityDispensed;
	private Double totalAmount;
	@Enumerated(EnumType.STRING)
	private PaymentMode paymentMode;

}
