package com.example.demo.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ZipCodeValidator implements ConstraintValidator<ZipCode, String> {
	
	private static final String ZIPCODE_REGEX = "^6\\d{2}(-\\d{3})?$";



	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		
		if(value == null || value.isBlank()) {
			
			return false;
		}
		
		return value.matches(ZIPCODE_REGEX); 
	}

}
