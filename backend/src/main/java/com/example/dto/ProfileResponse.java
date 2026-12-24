package com.example.dto;

import com.example.entites.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfileResponse {
	private Long id;
	private String fullName;
	private String email;
	private String phone;
	private Role role;
}
