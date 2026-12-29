package com.example.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class ProfileRequest {
	private String fullName;
	@Email
	private String email;
	@Size(max = 10, min = 10)
	private String phone;
	@Size(min = 8)
	private String password;
}
