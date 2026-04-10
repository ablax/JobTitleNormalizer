package me.ablax.normaliser.service;

import java.text.Normalizer;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Sanitizes job title input before comparison.
 */
public class Sanitiser {

    public static final String SOFTWARE = "software";
    public static final String ENGINEER = "engineer";

    private static final Set<String> STOP_WORDS = Set.of(
            "senior", "sr", "junior", "jr", "middle", "mid", "lead", "principal", "chief", "head", "assistant",
            "of", "and", "the"
    );

    private static final Map<String, String> SYNONYMS = Map.ofEntries(
            Map.entry("developer", ENGINEER),
            Map.entry("dev", ENGINEER),
            Map.entry("programmer", ENGINEER),
            Map.entry("java", SOFTWARE),
            Map.entry("c#", SOFTWARE),
            Map.entry("csharp", SOFTWARE),
            Map.entry("dotnet", SOFTWARE),
            Map.entry(".net", SOFTWARE),
            Map.entry("python", SOFTWARE),
            Map.entry("javascript", SOFTWARE),
            Map.entry("typescript", SOFTWARE)
    );

    /**
     * Returns a sanitized version of the input.
     *
     * @param input raw job title
     * @return sanitized job title
     */
    public String sanitise(final String input) {
        if (input == null || input.trim().isBlank()) {
            return "";
        }

        final String normalizedInput = cleanInput(input);
        final Set<String> normalizedTokens = new LinkedHashSet<>();

        for (final String rawToken : normalizedInput.split(" ")) {
            if (rawToken.isBlank()) {
                continue;
            }

            final String token = SYNONYMS.getOrDefault(rawToken, rawToken);

            if (token.isBlank() || STOP_WORDS.contains(token)) {
                continue;
            }

            normalizedTokens.add(token);
        }

        return String.join(" ", normalizedTokens);
    }

    /**
     * Normalizes the input string for token processing.
     *
     * @param input raw input
     * @return cleaned input
     */
    private String cleanInput(final String input) {
        String normalized = input.trim().toLowerCase(Locale.ROOT);
        normalized = Normalizer.normalize(normalized, Normalizer.Form.NFKC);
        normalized = normalized.replaceAll("[^a-z0-9#.+]+", " ");
        normalized = normalized.replaceAll("\\s+", " ");
        return normalized;
    }
}