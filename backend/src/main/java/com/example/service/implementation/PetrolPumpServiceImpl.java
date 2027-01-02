package com.example.service.implementation;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.customException.DeletionException;
import com.example.customException.NotRegisteredException;
import com.example.customException.PetrolPumpExists;
import com.example.dto.petrolPump.NewPetrolPump;
import com.example.dto.petrolPump.PetrolPumpResponse;
import com.example.dto.petrolPump.UpdatePetrolPump;
import com.example.entities.PetrolPump;
import com.example.entities.User;
import com.example.repository.PetrolPumpRepo;
import com.example.repository.UserRepo;
import com.example.service.PetrolPumpService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class PetrolPumpServiceImpl implements PetrolPumpService {
	private final PetrolPumpRepo petrolPumpRepo;
	private final UserRepo userRepo;

	@Override
	public List<PetrolPumpResponse> getAllPumps() {
		// TODO Auto-generated method stub
		return petrolPumpRepo.findAllPumps();
	}

	@Transactional
	@Override
	public String deleteById(Long id) {
		int deleted = petrolPumpRepo.deleteFromId(id);
		if (!petrolPumpRepo.existsById(id))
			throw new DeletionException("Id doesn't exits");

		return "Deleted Successfully";
	}

	@Transactional
	@Override
	public PetrolPumpResponse addNewPump(NewPetrolPump np) {
		User user = userRepo.findByEmail(np.getEmail());
		if (user == null)
			throw new NotRegisteredException("Please Register first");

		PetrolPump pump = new PetrolPump(np.getPumpName(), np.getAddress(), np.getCity(), np.getState(),
				np.getPincode(), np.getLongitude(), np.getLatitude(), np.getLicenseNo(), np.getContactNumber(), true,
				user);
		PetrolPump newy = petrolPumpRepo.save(pump);
		PetrolPumpResponse response = new PetrolPumpResponse(newy.getId(), newy.getPumpName(), newy.getAddress(),
				newy.getCity(), newy.getState(), newy.getPincode(), newy.getContactNumber());
		return response;
	}

	@Override
	public PetrolPumpResponse getPumpBy(Long id) {
		PetrolPump pump = petrolPumpRepo.findById(id)
				.orElseThrow(() -> new PetrolPumpExists("Petrol Pump Does't exists"));
		PetrolPumpResponse response = new PetrolPumpResponse(pump.getId(), pump.getPumpName(), pump.getAddress(),
				pump.getCity(), pump.getState(), pump.getPincode(), pump.getContactNumber());
		return response;
	}

	@Override
	@Transactional
	public PetrolPumpResponse updateById(UpdatePetrolPump updatedPump, Long id) {
		PetrolPump pump = petrolPumpRepo.findById(id).orElseThrow(() -> new PetrolPumpExists("Invalid Id"));
		pump.setPumpName(updatedPump.getPumpName());
		pump.setAddress(updatedPump.getAddress());
		pump.setCity(updatedPump.getCity());
		pump.setState(updatedPump.getState());
		pump.setPincode(updatedPump.getPincode());
		pump.setLongitude(updatedPump.getLongitude());
		pump.setLatitude(updatedPump.getLatitude());
		pump.setContactNumber(updatedPump.getContactNumber());
		PetrolPump newy = petrolPumpRepo.save(pump);
		PetrolPumpResponse response = new PetrolPumpResponse(newy.getId(), newy.getPumpName(), newy.getAddress(),
				newy.getCity(), newy.getState(), newy.getPincode(), newy.getContactNumber());
		return response;
	}
}