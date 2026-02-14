package com.rcart.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NO_CONTENT)
public class NoRecordFoundException extends Exception {
	public NoRecordFoundException(String message)
	{
		super(message);
	}

}
