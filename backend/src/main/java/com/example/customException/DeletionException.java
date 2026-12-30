package com.example.customException;

public class DeletionException extends RuntimeException {
	public DeletionException(String msg) {
		super(msg);
	}
}
