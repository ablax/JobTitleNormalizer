package me.ablax.normaliser.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SanitiserTest {

    private final Sanitiser sanitiser = new Sanitiser();

    @ParameterizedTest
    @CsvSource({
            "'Software engineer', 'software engineer'",
            "'  Software engineer  ', 'software engineer'",
            "'ACCOUNTANT', 'accountant'",
            "'Quantity Surveyor', 'quantity surveyor'"
    })
    void sanitise_shouldLowercaseAndTrimInput(final String input, final String expected) {
        String result = sanitiser.sanitise(input);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            "'developer', 'engineer'",
            "'dev', 'engineer'",
            "'programmer', 'engineer'",
            "'java engineer', 'software engineer'",
            "'c# developer', 'software engineer'",
            "'csharp developer', 'software engineer'",
            "'dotnet developer', 'software engineer'",
            "'.net developer', 'software engineer'",
            "'python developer', 'software engineer'",
            "'javascript developer', 'software engineer'",
            "'typescript developer', 'software engineer'"
    })
    void sanitise_shouldReplaceSynonyms(final String input, final String expected) {
        String result = sanitiser.sanitise(input);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            "'senior software engineer', 'software engineer'",
            "'jr java developer', 'software engineer'",
            "'chief accountant', 'accountant'",
            "'head of engineering', 'engineering'",
            "'assistant software engineer', 'software engineer'",
            "'principal architect', 'architect'"
    })
    void sanitise_shouldRemoveStopWords(final String input, final String expected) {
        String result = sanitiser.sanitise(input);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            "'software/software engineer', 'software engineer'",
            "'software-engineer', 'software engineer'",
            "'software_engineer', 'software engineer'",
            "'software, engineer', 'software engineer'",
            "'software   engineer', 'software engineer'"
    })
    void sanitise_shouldNormalizeSeparatorsAndWhitespace(final String input, final String expected) {
        String result = sanitiser.sanitise(input);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            "'software software engineer', 'software engineer'",
            "'developer developer', 'engineer'",
            "'java java developer', 'software engineer'"
    })
    void sanitise_shouldRemoveDuplicateTokensAndKeepOrder(final String input, final String expected) {
        String result = sanitiser.sanitise(input);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            ", ''",
            "'', ''",
            "'   ', ''"
    })
    void sanitise_shouldReturnEmptyString_forNullOrBlankInput(final String input, final String expected) {
        String result = sanitiser.sanitise(input);

        assertEquals(expected, result);
    }

    @Test
    void sanitise_shouldKeepUnknownWords() {
        String result = sanitiser.sanitise("mobile architect");

        assertEquals("mobile architect", result);
    }

    @Test
    void sanitise_shouldHandleMixedKnownAndUnknownWords() {
        String result = sanitiser.sanitise("senior java architect");

        assertEquals("software architect", result);
    }

    @Test
    void sanitise_shouldBeCaseInsensitive() {
        String result = sanitiser.sanitise("JaVa DeVeLoPeR");

        assertEquals("software engineer", result);
    }

    @Test
    void sanitise_shouldNotReturnBlankWhenMeaningfulTokensExist() {
        String result = sanitiser.sanitise("senior java developer");

        assertTrue(!result.isBlank());
    }
}