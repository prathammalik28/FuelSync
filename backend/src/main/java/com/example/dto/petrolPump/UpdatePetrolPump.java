package com.example.dto.petrolPump;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class UpdatePetrolPump {
	private String pumpName;
	private String address;
	private String City;
	private String state;
	private Integer pincode;
	private Double longitude;
	private Double latitude;
	private String contactNumber;
}
