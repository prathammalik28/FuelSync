package com.example.service.implementation;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.dto.user.ProfileRequest;
import com.example.dto.user.ProfileResponse;
import com.example.entities.User;
import com.example.entities.enums.Role;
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

	@Transactional
	@Override
	public void insertNewUser(ProfileRequest profileRequest) {
		User user = new User(profileRequest.getFullName(), profileRequest.getEmail(), profileRequest.getPhone(),
				profileRequest.getPassword(), Role.CUSTOMER, true, null);
		userRepo.save(user);
	}

	@Override
	public List<ProfileResponse> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepo.findAllUsers();
	}

}

