package me.ablax.normaliser;

import me.ablax.normaliser.service.Normaliser;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class NormaliserTest {

    @ParameterizedTest
    @ValueSource(strings = {"Architect", "Software engineer", "Quantity surveyor", "Accountant"})
    public void testDefaultTitles(final String jobTitle) {
        final Normaliser n = new Normaliser();
        final String normalisedTitle = n.normalise(jobTitle);
        assertEquals(jobTitle, normalisedTitle);
    }
}