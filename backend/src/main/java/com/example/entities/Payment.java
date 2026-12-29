package com.example.entities;

import java.math.BigDecimal;

import com.example.entities.enums.PaymentMode;
import com.example.entities.enums.PaymentStatus;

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

@AttributeOverride(name = "id", column = @Column(name = "paymentId"))
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payment extends BaseEntity {
	@ManyToOne
	@JoinColumn(name = "booking_id", nullable = false)
	private FuelBooking fuelBooking;
	private String gatewayOrderId;
	private String gatewayPaymentId;
	private String gatewaySignature;
	private BigDecimal amount;
	@Enumerated(EnumType.STRING)
	private PaymentMode paymentMode;
	@Enumerated(EnumType.STRING)
	private PaymentStatus paymentStatus;

}
