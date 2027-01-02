package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.dto.user.ProfileResponse;
import com.example.entities.User;

public interface UserRepo extends JpaRepository<User, Long> {

	@Query("""
			SELECT new com.example.dto.user.ProfileResponse(
			    u.id,
			    u.fullName,
			    u.email,
			    u.phone,
			    u.role
			)
			FROM User u
			""")
	List<ProfileResponse> findAllUsers();

	User findByEmail(String email);

}
