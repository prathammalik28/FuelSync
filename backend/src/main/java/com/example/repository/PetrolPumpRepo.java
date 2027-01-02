package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.dto.petrolPump.PetrolPumpResponse;
import com.example.entities.PetrolPump;

public interface PetrolPumpRepo extends JpaRepository<PetrolPump, Long> {

	@Query("""
			Select new com.example.dto.petrolPump.PetrolPumpResponse(
				p.id, p.pumpName, p.address, p.City, p.state, p.pincode, p.contactNumber
			)
			from PetrolPump p
			where p.isActive = true
			""")
	List<PetrolPumpResponse> findAllPumps();


	@Modifying
	@Query("""
			Update PetrolPump p
			set p.isActive = false
			where p.id = :id
			""")
	int deleteFromId(@Param("id") Long id);
}
