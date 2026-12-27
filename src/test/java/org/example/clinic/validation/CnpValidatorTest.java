package org.example.clinic.validation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CnpValidatorTest {

    private final CnpValidator validator = new CnpValidator();

    @ParameterizedTest
    @ValueSource(strings = {"5001011345676", "6005151345685", "5012311345692"})
    void shouldAcceptValidCnp(String cnp){
        assertTrue(validator.isValid(cnp, null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"5001011345670", "123", "abcdefghijklm", "50010113456767", "" })
    void shouldRejectInvalidCnp(String cnp){
        assertFalse(validator.isValid(cnp, null));
    }

    @Test
    void shouldLeaveNullToNotBlank(){
        assertTrue(validator.isValid(null, null));
    }
}
