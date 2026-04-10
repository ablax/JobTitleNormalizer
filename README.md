# Job Title Normaliser

A small Java utility that normalises free-text job titles to the closest title from a configured list.

It uses:
- input sanitisation (token cleanup + synonym mapping),
- Levenshtein-based similarity scoring,
- a configurable similarity threshold.

## Requirements

- Java 22
- Maven 3.8+

## Project Structure

- `Main.java` - example entry point.
- `/service/Normaliser.java` - core normalisation service.
- `/service/Sanitiser.java` - title sanitisation logic.
- `/config/Configuration.java` - configurable titles and threshold.
- `/strategy/LevenshteinDistanceStrategy.java` - similarity strategy.

## Build

```bash
mvn clean compile
```

## Run Tests

```bash
mvn test
```

## Run the Example

```bash
mvn package
java -cp target/classes me.ablax.normaliser.Main
```

## Usage in Code

```java
import me.ablax.normaliser.service.Normaliser;

public class Example {
    public static void main(String[] args) {
        Normaliser normaliser = new Normaliser();
        String normalised = normaliser.normalise("Senior Java Developer");
        System.out.println(normalised);
    }
}
```

## Customisation

### 1) Configure Allowed Job Titles

Update `Configuration` with your own list:

- default titles: `Architect`, `Software engineer`, `Quantity surveyor`, `Accountant`
- returned value is the closest match above the threshold

### 2) Adjust Similarity Threshold

`Configuration` default threshold is `0.50`.

- increase it for stricter matching,
- decrease it for more permissive matching.

### 3) Sanitisation Behavior

`Sanitiser` currently:
- lowercases and normalizes text,
- strips punctuation and duplicate spaces,
- removes common seniority/stop words,
- maps common synonyms (for example: `developer` -> `engineer`).

Set `sanitiseInput` to `false` in `Configuration` if you want raw-string matching.

## Notes

- If no title passes the threshold, the normaliser returns `"Unknown"`.
- Null/blank input also returns `"Unknown"`.

## Coverage Snapshot

Based on the generated coverage report (captured on `2026-04-10`):

- Class coverage: `80%` (`4/5`)
- Method coverage: `89.5%` (`17/19`)
- Branch coverage: `95.5%` (`42/44`)
- Line coverage: `93.1%` (`81/87`)

Package highlights:

- `me.ablax.normaliser.service`: `100%` line coverage
- `me.ablax.normaliser.strategy`: `100%` line coverage
- `me.ablax.normaliser` (entrypoint package): `0%` line coverage
