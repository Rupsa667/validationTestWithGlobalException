package com.example.payload;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

    public class StartsWithRupsaValidator implements ConstraintValidator<StartsWithRupsa,String> {

        @Override
        public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
            return value!=null && value.startsWith("Rupsa");
        }
    }
