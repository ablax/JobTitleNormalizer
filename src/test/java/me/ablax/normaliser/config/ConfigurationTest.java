package me.ablax.normaliser.config;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ConfigurationTest {

    @Test
    void defaultConstructor_shouldSetDefaultValues() {
        Configuration config = new Configuration();

        assertEquals(
                List.of("Architect", "Software engineer", "Quantity surveyor", "Accountant"),
                config.getJobTitles()
        );
        assertTrue(config.shouldSanitiseInput());
        assertEquals(0.50, config.getSimilarityThreshold(), 0.0001);
    }

    @Test
    void constructor_shouldSetProvidedValues() {
        List<String> jobTitles = List.of("Tester", "Manager");

        Configuration config = new Configuration(jobTitles, false, 0.75);

        assertEquals(jobTitles, config.getJobTitles());
        assertFalse(config.shouldSanitiseInput());
        assertEquals(0.75, config.getSimilarityThreshold(), 0.0001);
    }

}