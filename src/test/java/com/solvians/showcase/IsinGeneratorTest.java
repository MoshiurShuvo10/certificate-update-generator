package com.solvians.showcase;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IsinGeneratorTest {
    @Test
    void shouldGenerateCorrectCheckDigit() {
        IsinGenerator isinGenerator = new IsinGenerator() ;
        assertEquals(6, isinGenerator.generateCheckDigit("DE123456789")) ;
    }
}
