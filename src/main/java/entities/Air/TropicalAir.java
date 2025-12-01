package entities.Air;

import fileio.CommandInput;
import lombok.Getter;

@Getter
public class TropicalAir extends Air {
    private static final double MAX_SCORE = 82;
    private static final double OXYGEN_WEIGHT = 2.0;
    private static final double HUMIDITY_WEIGHT = 0.5;
    private static final double CO2_WEIGHT = 0.01;
    private static final double RAINFALL_BONUS_WEIGHT = 0.3;
    private static final double MAX_PERCENTAGE = 100.0;

    private final double co2Level;
    private double rainfall = 0;

    public TropicalAir(final String name, final double mass, final String type,
                       final double humidity, final double temperature,
                       final double oxygenLevel, final double co2Level) {
        super(name, mass, type, humidity, temperature, oxygenLevel);
        this.co2Level = co2Level;
    }

    /**
     * Gets the CO2 level rounded to two decimal places.
     *
     * @return The rounded CO2 level.
     */
    public double getCo2Level() {
        return Math.round(co2Level * MAX_PERCENTAGE) / MAX_PERCENTAGE;
    }

    /**
     * Gets the maximum possible quality score for Tropical Air.
     *
     * @return The max score (82.0).
     */
    @Override
    public double getMaxScore() {
        return MAX_SCORE;
    }

    /**
     * Calculates the air quality score based on oxygen, humidity, and CO2.
     * Adds a bonus if rainfall is present.
     *
     * @return The calculated air quality score.
     */
    @Override
    public double airQualityScore() {
        double score = (oxygenLevel * OXYGEN_WEIGHT)
                + (humidity * HUMIDITY_WEIGHT) - (co2Level * CO2_WEIGHT);
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, score));
        double finalScore = Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;

        if (rainfall > 0) {
            finalScore += rainfall * RAINFALL_BONUS_WEIGHT;
        }

        return Math.max(0, Math.min(MAX_PERCENTAGE, finalScore));
    }

    /**
     * Updates the rainfall amount based on the command input.
     *
     * @param commandInput The input command containing weather details.
     * @return True if rainfall was updated, false otherwise.
     */
    @Override
    public boolean changeWeatherImpact(final CommandInput commandInput) {
        if (commandInput.getRainfall() != 0) {
            rainfall = commandInput.getRainfall();
            return true;
        }
        return false;
    }

    /**
     * Resets the rainfall amount to zero.
     */
    @Override
    public void resetWeather() {
        rainfall = 0;
    }
}
