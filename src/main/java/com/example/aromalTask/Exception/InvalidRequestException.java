package com.example.aromalTask.Exception;

public class InvalidRequestException extends RuntimeException{

	public InvalidRequestException(String message) {
		super(message);
	}
}