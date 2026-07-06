package com.coddingShuttle.practice_department.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD , ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(
        validatedBy = {PrimeNumberValidator.class}
)
public @interface PrimeNumberValidation {
    String message() default "{Pls Enter Prime NUmber}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
