package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.example.dto.FuelTank.FuelTankResponse;
import com.example.entities.FuelTank;
import com.example.entities.PetrolPump;
import com.example.entities.enums.FuelType;

public interface FuelTankRepo extends JpaRepository<FuelTank, Long> {

	@Query("""
			Select new com.example.dto.FuelTank.FuelTankResponse(f.fuelType , f.capacity , f.presentStock ,
				f.thresholdStock , f.price) from FuelTank f
				where f.pump = :pump
			""")
	List<FuelTankResponse> findByPump(PetrolPump pump);

	@Modifying
	@Query("""
			update FuelTank f
			set f.price = :price
			where f.fuelType = :fuelType
			""")
	int updateByFuelType(FuelType fuelType, Double price);

}
//private FuelType fuelType;
//private Double capacity;
//private Double presentStock;
//private Double thresholdStock;
//private Double price
//;
