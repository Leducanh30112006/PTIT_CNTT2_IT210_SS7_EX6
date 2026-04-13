package com.ra.ptit_cntt2_it210_btvn_ss6.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MedCodeValidator implements ConstraintValidator<MedCode, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        return value.startsWith("MED_");
    }
}
