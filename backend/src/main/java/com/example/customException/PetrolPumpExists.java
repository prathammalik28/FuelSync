package com.example.customException;

public class PetrolPumpExists extends RuntimeException {
	public PetrolPumpExists(String msg) {
		super(msg);
	}
}
