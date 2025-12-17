package com.team6.groupProject.exceptions;

public class InvalidIDException extends RuntimeException {
	public InvalidIDException(String message) {
		super(message);
	}
	
	public InvalidIDException() {
		super();
	}
}
