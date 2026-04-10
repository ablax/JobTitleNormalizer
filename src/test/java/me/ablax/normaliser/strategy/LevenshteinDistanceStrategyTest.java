package me.ablax.normaliser.strategy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class LevenshteinDistanceStrategyTest {

    private final LevenshteinDistanceStrategy strategy = new LevenshteinDistanceStrategy();

    @ParameterizedTest
    @CsvSource({
            "'Software engineer', 'Software engineer', 1.0",
            "'software engineer', 'Software Engineer', 1.0",
            "'Accountant', 'Accountant', 1.0",
            "'accountant', 'Accountant', 1.0",
            "'Architect', 'Architect', 1.0",
            "'cat', 'cut', 0.6666667",
            "'cat', 'cats', 0.75",
            "'cats', 'cat', 0.75",
            "'Java engineer', 'Software engineer', 0.5882353",
            "'C# engineer', 'Software engineer', 0.5294117",
            "'Chief Accountant', 'Accountant', 0.625"
    })
    void compare_shouldReturnExpectedSimilarity_forHappyPathCases(
            final String input,
            final String jobTitle,
            final double expected
    ) {
        double result = strategy.compare(input, jobTitle);

        assertEquals(expected, result, 0.0001);
    }

    @ParameterizedTest
    @CsvSource({
            ", 'Software engineer'",
            "'Software engineer', ",
            ", ",
            "'', 'Software engineer'",
            "'Software engineer', ''",
            "'', ''",
            "'   ', 'Software engineer'",
            "'Software engineer', '   '",
            "'   ', '   '"
    })
    void compare_shouldReturnZero_forNullEmptyOrBlankInputs(
            final String input,
            final String jobTitle
    ) {
        double result = strategy.compare(input, jobTitle);

        assertEquals(0.0, result, 0.0001);
    }

    @ParameterizedTest
    @CsvSource({
            "'Software engineer', 'Software engineer'",
            "'software engineer', 'Software Engineer'",
            "'Java engineer', 'Software engineer'",
            "'Chief Accountant', 'Accountant'",
            "'Architect', 'Quantity surveyor'",
            "'accountant', 'Accountant'",
            "'cat', 'cut'",
            "'cat', 'cats'"
    })
    void compare_shouldAlwaysReturnValueBetweenZeroAndOne(
            final String input,
            final String jobTitle
    ) {
        double result = strategy.compare(input, jobTitle);

        assertTrue(result >= 0.0);
        assertTrue(result <= 1.0);
    }

    @Test
    void compare_shouldReturnHigherScore_forCloserMatch() {
        double closer = strategy.compare("Java engineer", "Software engineer");
        double further = strategy.compare("Java accountant", "Software engineer");

        assertTrue(closer > further);
    }

    @Test
    void compare_shouldReturnSameScore_whenArgumentsAreSwapped() {
        double first = strategy.compare("cat", "cats");
        double second = strategy.compare("cats", "cat");

        assertEquals(first, second, 0.0001);
    }

    @Test
    void compare_shouldIgnoreCase_forExactMatch() {
        double result = strategy.compare("software engineer", "Software Engineer");

        assertEquals(1.0, result, 0.0001);
    }

    @Test
    void compare_shouldIgnoreCase_forSimilarTitles() {
        double lowerCase = strategy.compare("chief accountant", "Accountant");
        double mixedCase = strategy.compare("Chief Accountant", "accountant");

        assertEquals(lowerCase, mixedCase, 0.0001);
    }

    @Test
    void compare_shouldReturnOne_forSingleCharacterExactMatch() {
        double result = strategy.compare("a", "a");

        assertEquals(1.0, result, 0.0001);
    }

    @Test
    void compare_shouldReturnZero_forCompletelyDifferentSingleCharacters() {
        double result = strategy.compare("a", "b");

        assertEquals(0.0, result, 0.0001);
    }

    @Test
    void compare_shouldReturnLowerScore_forVeryDifferentTitles() {
        double result = strategy.compare("Accountant", "Software engineer");

        assertTrue(result < 0.3);
    }

    @Test
    void compare_shouldReturnPositiveScore_forPartialMatch() {
        double result = strategy.compare("Engineer", "Software engineer");

        assertTrue(result > 0.0);
        assertTrue(result < 1.0);
    }

}