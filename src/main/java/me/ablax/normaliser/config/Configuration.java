package me.ablax.normaliser.config;

import java.util.List;

/**
 * Holds the configuration used by the normaliser.
 */
public class Configuration {

    private final List<String> jobTitles;
    private final boolean sanitiseInput;
    private final double similarityThreshold;

    /**
     * Creates a configuration with default values.
     */
    public Configuration() {
        this(List.of("Architect", "Software engineer", "Quantity surveyor", "Accountant"), true, 0.50);
    }

    /**
     * Creates a configuration with the given values.
     *
     * @param jobTitles configured job titles
     * @param sanitizeInput whether input should be sanitised before comparison
     * @param similarityThreshold minimum similarity score for a match
     */
    public Configuration(final List<String> jobTitles, final boolean sanitizeInput, final double similarityThreshold) {
        this.jobTitles = jobTitles;
        this.sanitiseInput = sanitizeInput;
        this.similarityThreshold = similarityThreshold;
    }

    /**
     * Returns the configured job titles.
     *
     * @return job titles
     */
    public List<String> getJobTitles() {
        return jobTitles;
    }

    /**
     * Returns whether input should be sanitised.
     *
     * @return {@code true} if sanitising is enabled
     */
    public boolean shouldSanitiseInput() {
        return sanitiseInput;
    }

    /**
     * Returns the minimum similarity score for a match.
     *
     * @return similarity threshold
     */
    public double getSimilarityThreshold() {
        return similarityThreshold;
    }
}