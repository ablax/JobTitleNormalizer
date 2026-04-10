package me.ablax.normaliser.config;

import java.util.List;

public class Configuration {

    private final List<String> jobTitles;
    private final boolean sanitiseInput;
    private final double similarityThreshold;

    /**
     * Constructs a Configuration with default job titles.
     */
    public Configuration() {
        this(List.of("Architect", "Software engineer", "Quantity surveyor", "Accountant"), true, 0.50);
    }

    /**
     * Constructs a Configuration with list of specified job titles.
     *
     * @param jobTitles the list of job titles to use
     */
    public Configuration(List<String> jobTitles, boolean sanitizeInput, double similarityThreshold) {
        this.jobTitles = jobTitles;
        this.sanitiseInput = sanitizeInput;
        this.similarityThreshold = similarityThreshold;
    }

    public List<String> getJobTitles() {
        return jobTitles;
    }

    public boolean shouldSanitiseInput() {
        return sanitiseInput;
    }

    public double getSimilarityThreshold() {
        return similarityThreshold;
    }
}
