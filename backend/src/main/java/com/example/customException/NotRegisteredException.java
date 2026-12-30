package com.example.customException;

public class NotRegisteredException extends RuntimeException {
	public NotRegisteredException(String msg) {
		super(msg);
	}
}
