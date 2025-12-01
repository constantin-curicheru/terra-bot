package entities.Air;

import fileio.CommandInput;
import lombok.Getter;

import java.util.Objects;

@Getter
public class TemperateAir extends Air {
    private static final double MAX_SCORE = 84;
    private static final double OXYGEN_WEIGHT = 2.0;
    private static final double HUMIDITY_WEIGHT = 0.7;
    private static final double POLLEN_WEIGHT = 0.1;
    private static final double SPRING_PENALTY = 15.0;
    private static final double MAX_PERCENTAGE = 100.0;

    private final double pollenLevel;
    private boolean isSpring = false;

    public TemperateAir(final String name, final double mass, final String type,
                        final double humidity, final double temperature,
                        final double oxygenLevel, final double pollenLevel) {
        super(name, mass, type, humidity, temperature, oxygenLevel);
        this.pollenLevel = pollenLevel;
    }

    /**
     * Gets the maximum possible quality score for Temperate Air.
     *
     * @return The max score (84.0).
     */
    @Override
    public double getMaxScore() {
        return MAX_SCORE;
    }

    /**
     * Calculates the air quality score based on oxygen, humidity, and pollen.
     * Applies a penalty if the season is Spring.
     *
     * @return The calculated air quality score.
     */
    @Override
    public double airQualityScore() {
        double score = (oxygenLevel * OXYGEN_WEIGHT)
                + (humidity * HUMIDITY_WEIGHT) - (pollenLevel * POLLEN_WEIGHT);
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, score));
        double finalScore = Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;

        if (isSpring) {
            finalScore -= SPRING_PENALTY;
        }

        return Math.max(0, Math.min(MAX_PERCENTAGE, finalScore));
    }

    /**
     * Updates the season based on the command input.
     *
     * @param commandInput The input command containing weather details.
     * @return True, if the season was set to Spring, false otherwise.
     */
    @Override
    public boolean changeWeatherImpact(final CommandInput commandInput) {
        if (Objects.equals(commandInput.getSeason(), "Spring")) {
            isSpring = true;
            return true;
        }
        return false;
    }

    /**
     * Resets the season status to default (not Spring).
     */
    @Override
    public void resetWeather() {
        isSpring = false;
    }
}
