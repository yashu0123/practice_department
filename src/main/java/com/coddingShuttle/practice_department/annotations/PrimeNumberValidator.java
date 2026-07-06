package com.coddingShuttle.practice_department.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PrimeNumberValidator implements ConstraintValidator<PrimeNumberValidation,Integer>{
    @Override
    public boolean isValid(Integer aLong, ConstraintValidatorContext constraintValidatorContext) {
        if(aLong==1)
            return false;
        for(int i =2 ; i*i <= aLong ; i++) {
            if(aLong%i==0)
                return false;
        }
        return true;
    }
}
