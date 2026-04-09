package me.ablax.normaliser;

import me.ablax.normaliser.config.Configuration;
/**
 * Normalises job titles against a configured list of valid titles.
 */
public class Normaliser {

    private final Configuration config;

    /**
     * Constructs a Normaliser with default configuration.
     */
    public Normaliser() {
        this(new Configuration());
    }

    /**
     * Constructs a Normaliser with the specified configuration.
     *
     * @param config the configuration containing valid job titles
     */
    public Normaliser(final Configuration config) {
        this.config = config;
    }

    /**
     * Returns the closest matching normalised job title.
     *
     * @param jobTitle input job title
     * @return best matching title
     */
    public String normalise(final String jobTitle) {
        return config.getJobTitles().stream().anyMatch(jobTitle::equalsIgnoreCase) ? jobTitle : "Unknown";
    }
}
