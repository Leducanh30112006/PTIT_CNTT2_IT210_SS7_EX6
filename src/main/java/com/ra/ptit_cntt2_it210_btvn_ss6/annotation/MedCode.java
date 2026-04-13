package com.ra.ptit_cntt2_it210_btvn_ss6.annotation;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = MedCodeValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface MedCode {
    String message() default "Mã khoa không hợp lệ! Phải bắt đầu bằng 'MED_'";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
