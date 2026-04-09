package me.ablax.normaliser.config;

import java.util.List;

public class Configuration {

    private final List<String> jobTitles;

    /**
     * Constructs a Configuration with default job titles.
     */
    public Configuration() {
        this(List.of("Architect", "Software engineer", "Quantity surveyor", "Accountant"));
    }

    /**
     * Constructs a Configuration with list of specified job titles.
     *
     * @param jobTitles the list of job titles to use
     */
    public Configuration(List<String> jobTitles) {
        this.jobTitles = jobTitles;
    }

    public List<String> getJobTitles() {
        return jobTitles;
    }
}
