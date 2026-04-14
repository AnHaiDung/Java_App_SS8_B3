package com.demo.ss8_b3.custom_validate;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Scanner;

public class WithdrawValidator implements ConstraintValidator<WithdrawVaild,Long> {
    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        if (value < 50000) {
            return false;
        }
        if (value % 10000 != 0) {
            return false;
        }
        return true;
    }
}
