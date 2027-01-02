package com.example.dto.petrolPump;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class UpdatePetrolPump {
	@NotNull
	@NotEmpty
	@NotBlank
	private String pumpName;
	@NotNull
	private String address;
	@NotNull
	private String City;
	@NotNull
	private String state;
	@NotNull
	private Integer pincode;
	@NotNull
	private Double longitude;
	@NotNull
	private Double latitude;
	@Size(max = 10, min = 10)
	private String contactNumber;
}
