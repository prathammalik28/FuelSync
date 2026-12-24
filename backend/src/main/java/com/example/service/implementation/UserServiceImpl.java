package com.example.service.implementation;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dto.ProfileResponse;
import com.example.entites.User;
import com.example.repository.UserRepo;
import com.example.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserRepo userRepo;

	@Override
	public ProfileResponse getProfile(Long id) {
		User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("Id not fund"));
		return new ProfileResponse(user.getId(), user.getFullName(), user.getEmail(), user.getPhone(), user.getRole());
	}

}
