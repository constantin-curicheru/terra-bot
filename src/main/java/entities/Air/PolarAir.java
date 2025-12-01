package entities.Air;

import fileio.CommandInput;
import lombok.Getter;

@Getter
public class PolarAir extends Air {
    private static final double MAX_SCORE = 142;
    private static final double OXYGEN_WEIGHT = 2.0;
    private static final double ICE_WEIGHT = 0.05;
    private static final double WIND_PENALTY_WEIGHT = 0.2;
    private static final double MAX_PERCENTAGE = 100.0;

    private final double iceCrystalConcentration;
    private double windSpeed = 0;

    public PolarAir(final String name, final double mass, final String type,
                    final double humidity, final double temperature,
                    final double oxygenLevel, final double iceCrystalConcentration) {
        super(name, mass, type, humidity, temperature, oxygenLevel);
        this.iceCrystalConcentration = iceCrystalConcentration;
    }

    /**
     * Gets the maximum possible quality score for Polar Air.
     *
     * @return The max score (142.0).
     */
    @Override
    public double getMaxScore() {
        return MAX_SCORE;
    }

    /**
     * Calculates the air quality score based on oxygen, temperature, and ice crystals.
     * Applies a penalty based on wind speed.
     *
     * @return The calculated air quality score.
     */
    @Override
    public double airQualityScore() {
        double score = (oxygenLevel * OXYGEN_WEIGHT) + (MAX_PERCENTAGE - Math.abs(temperature))
                - (iceCrystalConcentration * ICE_WEIGHT);
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, score));
        double finalScore = Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;

        if (windSpeed > 0) {
            finalScore -= windSpeed * WIND_PENALTY_WEIGHT;
        }

        return Math.max(0, Math.min(MAX_PERCENTAGE, finalScore));
    }

    /**
     * Updates the wind speed based on the command input.
     *
     * @param commandInput The input command containing weather details.
     * @return True if the wind speed was updated, false otherwise.
     */
    @Override
    public boolean changeWeatherImpact(final CommandInput commandInput) {
        if (commandInput.getWindSpeed() != 0 && !commandInput.isDesertStorm()) {
            windSpeed = commandInput.getWindSpeed();
            return true;
        }
        return false;
    }

    /**
     * Resets the wind speed to zero.
     */
    @Override
    public void resetWeather() {
        windSpeed = 0;
    }
}
