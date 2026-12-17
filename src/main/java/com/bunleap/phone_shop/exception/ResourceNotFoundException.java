package com.bunleap.phone_shop.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends ApiException {

	public ResourceNotFoundException(String resourname ,Integer id) {
		super(HttpStatus.NOT_FOUND,String.format("%s with id = %id not found",resourname,id));
		
	}

}
