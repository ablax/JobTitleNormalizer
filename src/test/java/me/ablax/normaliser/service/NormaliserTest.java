package me.ablax.normaliser.service;

import me.ablax.normaliser.config.Configuration;
import me.ablax.normaliser.strategy.LevenshteinDistanceStrategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NormaliserTest {

    @ParameterizedTest
    @CsvSource({
            "'Accountant', 'Accountant'",
            "'Software engineer', 'Software engineer'",
            "'Architect', 'Architect'",
            "'Quantity surveyor', 'Quantity surveyor'"
    })
    void normalise_shouldReturnExactMatch_forConfiguredTitles(final String input, final String expected) {
        Configuration config = createConfig(
                List.of("Architect", "Software engineer", "Quantity surveyor", "Accountant"),
                true,
                0.5
        );
        Normaliser normaliser = new Normaliser(config, new LevenshteinDistanceStrategy());

        String result = normaliser.normalise(input);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            "'Java engineer', 'Software engineer'",
            "'C# engineer', 'Software engineer'",
            "'Chief Accountant', 'Accountant'",
            "'Senior Java developer', 'Software engineer'"
    })
    void normalise_shouldReturnClosestMatch_whenSanitisingIsEnabled(final String input, final String expected) {
        Configuration config = createConfig(
                List.of("Architect", "Software engineer", "Quantity surveyor", "Accountant"),
                true,
                0.5
        );
        Normaliser normaliser = new Normaliser(config, new LevenshteinDistanceStrategy());

        String result = normaliser.normalise(input);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            "'Java engineer', 'Software engineer'",
            "'Chief Accountant', 'Accountant'",
            "'accountant', 'Accountant'"
    })
    void normalise_shouldReturnClosestMatch_caseInsensitive(final String input, final String expected) {
        Configuration config = createConfig(
                List.of("Architect", "Software engineer", "Quantity surveyor", "Accountant"),
                true,
                0.5
        );
        Normaliser normaliser = new Normaliser(config, new LevenshteinDistanceStrategy());

        String result = normaliser.normalise(input);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            ", 'Unknown'",
            "'', 'Unknown'",
            "'   ', 'Unknown'"
    })
    void normalise_shouldReturnUnknown_forNullOrBlankInput(final String input, final String expected) {
        Configuration config = createConfig(
                List.of("Architect", "Software engineer", "Quantity surveyor", "Accountant"),
                true,
                0.5
        );
        Normaliser normaliser = new Normaliser(config, new LevenshteinDistanceStrategy());

        String result = normaliser.normalise(input);

        assertEquals(expected, result);
    }

    @Test
    void normalise_shouldReturnUnknown_whenBestScoreIsBelowThreshold() {
        Configuration config = createConfig(
                List.of("Architect", "Software engineer", "Quantity surveyor", "Accountant"),
                false,
                0.60
        );
        Normaliser normaliser = new Normaliser(config, new LevenshteinDistanceStrategy());

        String result = normaliser.normalise("Java engineer");

        assertEquals("Unknown", result);
    }

    @Test
    void normalise_shouldUseRawInput_whenSanitisingIsDisabled() {
        Configuration config = createConfig(
                List.of("Architect", "Software engineer", "Quantity surveyor", "Accountant"),
                false,
                0.5
        );
        Normaliser normaliser = new Normaliser(config, new LevenshteinDistanceStrategy());

        String result = normaliser.normalise("Accountant");

        assertEquals("Accountant", result);
    }

    @Test
    void normalise_shouldStillReturnBestMatch_whenSanitisingIsDisabled() {
        Configuration config = createConfig(
                List.of("Architect", "Software engineer", "Quantity surveyor", "Accountant"),
                false,
                0.5
        );
        Normaliser normaliser = new Normaliser(config, new LevenshteinDistanceStrategy());

        String result = normaliser.normalise("Software enginer");

        assertEquals("Software engineer", result);
    }

    @Test
    void normalise_shouldReturnUnknown_whenConfigurationHasNoTitles() {
        Configuration config = createConfig(List.of(), true, 0.5);
        Normaliser normaliser = new Normaliser(config, new LevenshteinDistanceStrategy());

        String result = normaliser.normalise("Accountant");

        assertEquals("Unknown", result);
    }

    private Configuration createConfig(
            final List<String> jobTitles,
            final boolean shouldSanitise,
            final double similarityThreshold
    ) {
        return new Configuration() {
            @Override
            public List<String> getJobTitles() {
                return jobTitles;
            }

            @Override
            public boolean shouldSanitiseInput() {
                return shouldSanitise;
            }

            @Override
            public double getSimilarityThreshold() {
                return similarityThreshold;
            }
        };
    }
}