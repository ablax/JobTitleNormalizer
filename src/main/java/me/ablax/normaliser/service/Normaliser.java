package me.ablax.normaliser.service;

import me.ablax.normaliser.config.Configuration;
import me.ablax.normaliser.strategy.ComparisonStrategy;
import me.ablax.normaliser.strategy.LevenshteinDistanceStrategy;

import java.util.Locale;

/**
 * Normalises job titles using configured titles and a comparison strategy.
 */
public class Normaliser {

    private final Configuration config;
    private final ComparisonStrategy strategy;
    private final Sanitiser sanitiser;

    /**
     * Creates a normaliser with default configuration.
     */
    public Normaliser() {
        this(new Configuration(), new LevenshteinDistanceStrategy());
    }

    /**
     * Creates a normaliser with the given configuration and comparison strategy.
     *
     * @param config configuration for job titles and matching
     * @param comparisonStrategy strategy used to compare titles
     */
    public Normaliser(final Configuration config, final ComparisonStrategy comparisonStrategy) {
        this.config = config;
        this.strategy = comparisonStrategy;
        this.sanitiser = new Sanitiser();
    }

    /**
     * Returns the closest matching configured job title.
     *
     * @param jobTitle input job title
     * @return matching configured title, or {@code "Unknown"} if no match is found
     */
    public String normalise(final String jobTitle) {
        if (jobTitle == null || jobTitle.trim().isBlank()) {
            return "Unknown";
        }

        boolean shouldSanitise = this.config.shouldSanitiseInput();

        final String processedTitle = shouldSanitise
                ? this.sanitiser.sanitise(jobTitle)
                : jobTitle.trim().toLowerCase();

        String bestMatch = "Unknown";
        double bestScore = 0.0;

        for (final String configuredTitle : this.config.getJobTitles()) {
            final String processedConfiguredTitle = shouldSanitise
                    ? this.sanitiser.sanitise(configuredTitle)
                    : configuredTitle.trim().toLowerCase(Locale.ROOT);

            final double score = this.strategy.compare(processedTitle, processedConfiguredTitle);

            if (score > bestScore) {
                bestScore = score;
                bestMatch = configuredTitle;
            }
        }

        return bestScore >= this.config.getSimilarityThreshold() ? bestMatch : "Unknown";
    }
}