package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StringProcessorTest {

    @Test
    void whenReverseValidStringThenReturnReversed() {
        // Arrange
        var processor = new StringProcessor();
        var input = "hello";

        // Act
        var result = processor.reverse(input);

        // Assert
        assertEquals("olleh", result);
    }

    @Test
    void whenReverseNullThenThrowException() {
        // Arrange
        var processor = new StringProcessor();

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            processor.reverse(null);
        });
    }

    @Test
    void whenReverseEmptyStringThenReturnEmpty() {
        // Arrange
        var processor = new StringProcessor();
        var input = "";

        // Act
        var result = processor.reverse(input);

        // Assert
        assertEquals("", result);
    }

    @Test
    void whenIsPalindromeValidPalindromeThenTrue() {
        // Arrange
        var processor = new StringProcessor();
        var input = "racecar";

        // Act
        var result = processor.isPalindrome(input);

        // Assert
        assertTrue(result);
    }

    @Test
    void whenIsPalindromeWithSpacesAndPunctuationThenTrue() {
        // Arrange
        var processor = new StringProcessor();
        var input = "A man a plan a canal Panama";

        // Act
        var result = processor.isPalindrome(input);

        // Assert
        assertTrue(result);
    }

    @Test
    void whenIsPalindromeNotPalindromeThenFalse() {
        // Arrange
        var processor = new StringProcessor();
        var input = "hello";

        // Act
        var result = processor.isPalindrome(input);

        // Assert
        assertFalse(result);
    }

    @Test
    void whenIsPalindromeNullThenFalse() {
        // Arrange
        var processor = new StringProcessor();

        // Act
        var result = processor.isPalindrome(null);

        // Assert
        assertFalse(result);
    }

    @Test
    void whenIsPalindromeEmptyThenFalse() {
        // Arrange
        var processor = new StringProcessor();
        var input = "";

        // Act
        var result = processor.isPalindrome(input);

        // Assert
        assertFalse(result);
    }

    @Test
    void whenCountVowelsWithVowelsThenReturnCount() {
        // Arrange
        var processor = new StringProcessor();
        var input = "hello";

        // Act
        var result = processor.countVowels(input);

        // Assert
        assertEquals(2, result);
    }

    @Test
    void whenCountVowelsWithAllVowelsThenReturnFive() {
        // Arrange
        var processor = new StringProcessor();
        var input = "aeiou";

        // Act
        var result = processor.countVowels(input);

        // Assert
        assertEquals(5, result);
    }

    @Test
    void whenCountVowelsWithUpperCaseVowelsThenReturnCount() {
        // Arrange
        var processor = new StringProcessor();
        var input = "HELLO";

        // Act
        var result = processor.countVowels(input);

        // Assert
        assertEquals(2, result);
    }

    @Test
    void whenCountVowelsNoVowelsThenReturnZero() {
        // Arrange
        var processor = new StringProcessor();
        var input = "bcdfg";

        // Act
        var result = processor.countVowels(input);

        // Assert
        assertEquals(0, result);
    }

    @Test
    void whenCountVowelsNullThenReturnZero() {
        // Arrange
        var processor = new StringProcessor();

        // Act
        var result = processor.countVowels(null);

        // Assert
        assertEquals(0, result);
    }

    @Test
    void whenCountVowelsEmptyThenReturnZero() {
        // Arrange
        var processor = new StringProcessor();
        var input = "";

        // Act
        var result = processor.countVowels(input);

        // Assert
        assertEquals(0, result);
    }

    @Test
    void whenCapitalizeWordsValidStringThenReturnCapitalized() {
        // Arrange
        var processor = new StringProcessor();
        var input = "hello world";

        // Act
        var result = processor.capitalizeWords(input);

        // Assert
        assertEquals("Hello World", result);
    }

    @Test
    void whenCapitalizeWordsWithMixedCaseThenReturnCapitalized() {
        // Arrange
        var processor = new StringProcessor();
        var input = "hELLo WoRLd";

        // Act
        var result = processor.capitalizeWords(input);

        // Assert
        assertEquals("Hello World", result);
    }

    @Test
    void whenCapitalizeWordsSingleWordThenReturnCapitalized() {
        // Arrange
        var processor = new StringProcessor();
        var input = "hello";

        // Act
        var result = processor.capitalizeWords(input);

        // Assert
        assertEquals("Hello", result);
    }

    @Test
    void whenCapitalizeWordsSingleCharacterThenReturnCapitalized() {
        // Arrange
        var processor = new StringProcessor();
        var input = "a b c";

        // Act
        var result = processor.capitalizeWords(input);

        // Assert
        assertEquals("A B C", result);
    }

    @Test
    void whenCapitalizeWordsNullThenReturnNull() {
        // Arrange
        var processor = new StringProcessor();

        // Act
        var result = processor.capitalizeWords(null);

        // Assert
        assertNull(result);
    }

    @Test
    void whenCapitalizeWordsEmptyThenReturnEmpty() {
        // Arrange
        var processor = new StringProcessor();
        var input = "";

        // Act
        var result = processor.capitalizeWords(input);

        // Assert
        assertEquals("", result);
    }

    @Test
    void whenCapitalizeWordsWithMultipleSpacesThenHandleCorrectly() {
        // Arrange
        var processor = new StringProcessor();
        var input = "hello   world";

        // Act
        var result = processor.capitalizeWords(input);

        // Assert
        assertEquals("Hello   World", result);
    }

    @Test
    void whenIsNumericValidNumberThenTrue() {
        // Arrange
        var processor = new StringProcessor();
        var input = "12345";

        // Act
        var result = processor.isNumeric(input);

        // Assert
        assertTrue(result);
    }

    @Test
    void whenIsNumericWithLettersThenFalse() {
        // Arrange
        var processor = new StringProcessor();
        var input = "123abc";

        // Act
        var result = processor.isNumeric(input);

        // Assert
        assertFalse(result);
    }

    @Test
    void whenIsNumericWithSpecialCharactersThenFalse() {
        // Arrange
        var processor = new StringProcessor();
        var input = "123-456";

        // Act
        var result = processor.isNumeric(input);

        // Assert
        assertFalse(result);
    }

    @Test
    void whenIsNumericNullThenFalse() {
        // Arrange
        var processor = new StringProcessor();

        // Act
        var result = processor.isNumeric(null);

        // Assert
        assertFalse(result);
    }

    @Test
    void whenIsNumericEmptyThenFalse() {
        // Arrange
        var processor = new StringProcessor();
        var input = "";

        // Act
        var result = processor.isNumeric(input);

        // Assert
        assertFalse(result);
    }

    @Test
    void whenIsNumericSingleDigitThenTrue() {
        // Arrange
        var processor = new StringProcessor();
        var input = "5";

        // Act
        var result = processor.isNumeric(input);

        // Assert
        assertTrue(result);
    }
}

