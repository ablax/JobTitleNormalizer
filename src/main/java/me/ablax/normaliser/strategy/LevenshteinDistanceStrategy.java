package me.ablax.normaliser.strategy;

import java.util.Arrays;
import java.util.Locale;

/**
 * Compares two job titles using Levenshtein distance.
 */
public class LevenshteinDistanceStrategy implements ComparisonStrategy {

    /**
     * Returns a similarity score between the input and the job title.
     *
     * @param input    input job title
     * @param jobTitle normalized job title
     * @return similarity score between {@code 0.0} and {@code 1.0}
     */
    @Override
    public double compare(final String input, final String jobTitle) {
        if (input == null || jobTitle == null || input.trim().isBlank() || jobTitle.trim().isBlank()) {
            return 0.0;
        }

        final String inputLowered = input.trim().toLowerCase(Locale.ROOT);
        final String titleLowered = jobTitle.trim().toLowerCase(Locale.ROOT);

        int maxLength = Math.max(inputLowered.length(), titleLowered.length());
        int neededChanges = calculate(inputLowered, titleLowered);

        return 1.0 - ((double) neededChanges / (double) maxLength);
    }

    /**
     * Calculates the Levenshtein distance between two strings.
     *
     * @param input      first value
     * @param comparison second value
     * @return number of changes needed to transform one string into the other
     */
    private int calculate(final String input, final String comparison) {
        int[][] compArr = new int[input.length() + 1][comparison.length() + 1];

        for (int i = 0; i <= input.length(); i++) {
            for (int j = 0; j <= comparison.length(); j++) {
                if (i == 0) {
                    compArr[i][j] = j;
                } else if (j == 0) {
                    compArr[i][j] = i;
                } else {
                    compArr[i][j] = min(compArr[i - 1][j - 1] +
                                        costOfSubstitution(input.charAt(i - 1), comparison.charAt(j - 1)),
                            compArr[i - 1][j] + 1, compArr[i][j - 1] + 1);
                }
            }
        }

        return compArr[input.length()][comparison.length()];
    }

    /**
     * Returns the substitution cost for two characters.
     *
     * @param a first character
     * @param b second character
     * @return {@code 0} if the characters are equal, otherwise {@code 1}
     */
    private int costOfSubstitution(char a, char b) {
        return a == b ? 0 : 1;
    }

    /**
     * Returns the smallest value from the given numbers.
     *
     * @param numbers values to compare
     * @return smallest value
     */
    private int min(int... numbers) {
        return Arrays.stream(numbers).min().orElse(Integer.MAX_VALUE);
    }
}