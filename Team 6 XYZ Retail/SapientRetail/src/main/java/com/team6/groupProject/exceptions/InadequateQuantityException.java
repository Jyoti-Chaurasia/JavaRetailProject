package com.team6.groupProject.exceptions;

public class InadequateQuantityException extends RuntimeException {
	public InadequateQuantityException(String message) {
		super(message);
	}
	
	public InadequateQuantityException() {
		super();
	}

}
