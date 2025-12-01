package entities.Air;

import fileio.CommandInput;
import lombok.Getter;

@Getter
public final class DesertAir extends Air {
    private static final double MAX_SCORE = 65;
    private static final double OXYGEN_WEIGHT = 2.0;
    private static final double DUST_WEIGHT = 0.2;
    private static final double TEMP_WEIGHT = 0.3;
    private static final double STORM_PENALTY = 30.0;
    private static final double MAX_PERCENTAGE = 100.0;

    private final double dustParticles;
    private boolean isStorm = false;

    public DesertAir(final String name, final double mass, final String type,
                     final double humidity, final double temperature,
                     final double oxygenLevel, final double dustParticles) {
        super(name, mass, type, humidity, temperature, oxygenLevel);
        this.dustParticles = dustParticles;
    }

    /**
     * Gets the maximum possible quality score for Desert Air.
     *
     * @return The max score (65.0).
     */
    @Override
    public double getMaxScore() {
        return MAX_SCORE;
    }

    /**
     * Calculates the air quality score based on oxygen, dust, and temperature.
     * Applies a penalty if a storm is active.
     *
     * @return The calculated air quality score.
     */
    @Override
    public double airQualityScore() {
        double score = (oxygenLevel * OXYGEN_WEIGHT)
                - (dustParticles * DUST_WEIGHT) - (temperature * TEMP_WEIGHT);
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, score));
        double finalScore = Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;

        if (isStorm) {
            finalScore -= STORM_PENALTY;
        }
        return Math.max(0, Math.min(MAX_PERCENTAGE, finalScore));
    }

    /**
     * Updates the weather state based on the command input.
     * Activates a storm if indicated.
     *
     * @param commandInput The input command containing weather details.
     * @return True if the weather changed, false otherwise.
     */
    @Override
    public boolean changeWeatherImpact(final CommandInput commandInput) {
        if (commandInput.isDesertStorm()) {
            isStorm = true;
            return true;
        }
        return false;
    }

    /**
     * Resets the storm status to false.
     */
    @Override
    public void resetWeather() {
        isStorm = false;
    }
}
