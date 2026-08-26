package com.solvians.showcase;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class IsinGenerator {

    private static final String LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String ALPHANUMERIC ="ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    // returns the actual final result
    // 2 random uppercase alphabets + 9 random alphanumeric characters + 1 check digit
    public String generateIsin() {
        String isinWithoutCheckDigit = generateIsinWithoutCheckDigit() ;
        int checkDigit = generateCheckDigit(isinWithoutCheckDigit) ;

        return isinWithoutCheckDigit + checkDigit ;
    }

    // 2 random uppercase alphabets + 9 random alphanumeric characters
    public String generateIsinWithoutCheckDigit() {

        StringBuilder isinWithoutCheckDigit = new StringBuilder(11) ;

        ThreadLocalRandom random = ThreadLocalRandom.current();

        for(int i = 0 ; i < 2 ; i++) {
            isinWithoutCheckDigit.append(LETTERS.charAt(random.nextInt(LETTERS.length()))) ;
        }

        for(int i = 0 ; i < 9 ; i++) {
            isinWithoutCheckDigit.append(ALPHANUMERIC.charAt(random.nextInt(ALPHANUMERIC.length()))) ;
        }

        return isinWithoutCheckDigit.toString() ;
    }

    public int generateCheckDigit(String isinWithoutCheckDigit) {
        List<Integer> digits = convertToDigits(isinWithoutCheckDigit);

        int sum = 0;

        boolean multiplyByTwo = true;

        for (int i = digits.size() - 1; i >= 0; i--) {
            int value = digits.get(i);

            if (multiplyByTwo) {
                value *= 2;
            }

            sum += value / 10;
            sum += value % 10;

            multiplyByTwo = !multiplyByTwo;
        }

        return (10 - (sum % 10)) % 10;
    }

    public List<Integer> convertToDigits(String isinWithoutCheckDigit) {
        List<Integer> digits = new ArrayList<>();

        for (char character : isinWithoutCheckDigit.toCharArray()) {

            if (character >= 'A' && character <= 'Z') {
                int value = character - 'A' + 10;

                digits.add(value / 10);
                digits.add(value % 10);

            } else if (character >= '0' && character <= '9') {
                digits.add(character - '0');

            } else {
                throw new IllegalArgumentException("Invalid character in ISIN: " + character);
            }
        }

        return digits;
    }
}
