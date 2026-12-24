package org.example.clinic.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CnpValidator implements ConstraintValidator<ValidCnp, String> {
    private static final int CNP_LENGTH = 13;
    private static final int[] WEIGHTS = {2, 7, 9, 1, 4, 6, 3, 5, 8, 2, 7, 9};

    @Override
    public boolean isValid(String cnp, ConstraintValidatorContext context){
        if(cnp == null){
            return true;
        }
        if (!cnp.matches("\\d{" + CNP_LENGTH + "}")) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < WEIGHTS.length; i++){
            sum += Character.getNumericValue(cnp.charAt(i)) * WEIGHTS[i];
        }
        int control = sum % 11;
        if (control == 10){
            control = 1;
        }
        return control == Character.getNumericValue(cnp.charAt(CNP_LENGTH - 1));    }
}
