package me.ablax.normaliser.service;

import me.ablax.normaliser.config.Configuration;
import me.ablax.normaliser.strategy.ComparisonStrategy;
import me.ablax.normaliser.strategy.LevenshteinDistanceStrategy;


/**
 * Normalises job titles against a configured list of valid titles.
 */
public class Normaliser {

    private final Configuration config;
    private final ComparisonStrategy strategy;
    private final Sanitiser sanitiser;

    /**
     * Constructs a Normaliser with default configuration.
     */
    public Normaliser() {
        this(new Configuration(), new LevenshteinDistanceStrategy());
    }

    /**
     * Constructs a Normaliser with the specified configuration.
     *
     * @param config             the configuration containing valid job titles
     * @param comparisonStrategy the comparison strategy used by normaliser
     */
    public Normaliser(final Configuration config, final ComparisonStrategy comparisonStrategy) {
        this.config = config;
        this.strategy = comparisonStrategy;
        this.sanitiser = new Sanitiser();
    }

    /**
     * Returns the closest matching normalised job title.
     *
     * @param jobTitle input job title
     * @return best matching title
     */
    public String normalise(final String jobTitle) {
        if (jobTitle == null || jobTitle.trim().isBlank()) {
            return "Unknown";
        }

        boolean shouldSanitise = this.config.shouldSanitiseInput();

        final String processedTitle = shouldSanitise
                ? this.sanitiser.sanitise(jobTitle)
                : jobTitle;

        String bestMatch = "Unknown";
        double bestScore = 0.0;

        for (final String configuredTitle : this.config.getJobTitles()) {
            final String processedConfiguredTitle = shouldSanitise
                    ? this.sanitiser.sanitise(configuredTitle)
                    : configuredTitle;

            final double score = this.strategy.compare(processedTitle, processedConfiguredTitle);

            if (score > bestScore) {
                bestScore = score;
                bestMatch = configuredTitle;
            }
        }

        return bestScore >= this.config.getSimilarityThreshold() ? bestMatch : "Unknown";
    }
}
