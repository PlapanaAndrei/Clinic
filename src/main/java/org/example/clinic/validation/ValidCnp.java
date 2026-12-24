package org.example.clinic.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = CnpValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidCnp {
    String message() default "Invalid CNP";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
