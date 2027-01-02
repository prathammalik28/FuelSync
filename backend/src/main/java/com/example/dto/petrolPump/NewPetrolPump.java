package com.example.dto.petrolPump;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class NewPetrolPump {
	@NotBlank
	@NotEmpty
	@NotNull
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
	@Column(unique = true)
	@NotNull
	private String licenseNo;
	@NotNull
	@Size(min = 10, max = 10)
	private String contactNumber;
	@NotNull
	@Email
	private String email;
}
