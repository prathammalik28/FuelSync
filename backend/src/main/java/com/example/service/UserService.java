package com.example.service;

import org.jspecify.annotations.Nullable;

import com.example.dto.ProfileResponse;

public interface UserService {

	ProfileResponse getProfile(Long id);

	
	
	
}
