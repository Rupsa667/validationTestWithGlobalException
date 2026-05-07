package com.example.payload;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy=StartsWithRupsaValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)

public @interface StartsWithRupsa {

        String message() default "FIRSTNAME MUST START WITH 'Rupsa'!!!";
        Class<?>[] groups() default {};
        Class<? extends Payload>[] payload() default {};
    }

