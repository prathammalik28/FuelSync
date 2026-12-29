package com.example.service;

import java.util.List;

import com.example.dto.user.ProfileRequest;
import com.example.dto.user.ProfileResponse;

public interface UserService {

	ProfileResponse getProfile(Long id);

	void insertNewUser(ProfileRequest profileRequest);

	List<ProfileResponse> getAllUsers();
	
	
	
}
