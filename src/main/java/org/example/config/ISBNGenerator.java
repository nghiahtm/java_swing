package org.example.config;

import java.util.Random;

public class ISBNGenerator {
    public static String generateISBN() {
        String groupIdentifier = "978";
        Random random = new Random();
        String publisherIdentifier = String.format("%09d", random.nextInt(1000000000));
        String isbnWithoutCheckDigit = groupIdentifier + publisherIdentifier;
        char checkDigit = calculateCheckDigit(isbnWithoutCheckDigit);
        return isbnWithoutCheckDigit + checkDigit;
    }

    public static char calculateCheckDigit(String isbnWithoutCheckDigit) {
        int sum = 0;
        for (int i = 0; i < isbnWithoutCheckDigit.length(); i++) {
            int digit = Character.getNumericValue(isbnWithoutCheckDigit.charAt(i));
            sum += (i % 2 == 0) ? digit : digit * 3;
        }
        int remainder = sum % 10;
        return (remainder == 0) ? '0' : (char) ((10 - remainder) + '0');
    }
}
