package com.example.entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Table(name = "petrol_pumps")
public class PetrolPump {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String pumpName;
	private String address;
	private String City;
	private String state;
	private Integer pincode;
	private Double longitude;
	private Double latitude;
	@Column(unique = true)
	private String licenseNo;
	private String contactNumber;
	private boolean isActive;
	@ManyToOne
	@JoinColumn(name = "admin_id" , nullable = false)
	private User admin;
}
