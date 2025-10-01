package com.example.demo.validation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Constraint(validatedBy = ZipCodeValidator.class) // Connects annotation to validation logic
@Target({ ElementType.FIELD, ElementType.PARAMETER })  // Can be applied to fields or method params
@Retention(RetentionPolicy.RUNTIME)
public @interface ZipCode {
	
	String message() default "Invalid ZipCode , Please Check your ZipCode"; // Error message
	
Class<?>[] groups() default {}; // Grouping for validation (advanced)

    
    Class<? extends Payload>[] payload() default {}; // Metadata (advanced)
    

}
