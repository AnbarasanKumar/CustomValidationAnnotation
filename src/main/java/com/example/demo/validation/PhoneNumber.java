package com.example.demo.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PhoneNumberValidator.class) // Connects annotation to validation logic
@Target({ ElementType.FIELD, ElementType.PARAMETER }) // Can be applied to fields or method params
@Retention(RetentionPolicy.RUNTIME)
public @interface PhoneNumber {
    
	String message() default "Invalid phone number"; // Error message
	
    Class<?>[] groups() default {}; // Grouping for validation (advanced)

    
    Class<? extends Payload>[] payload() default {}; // Metadata (advanced)
    
}
