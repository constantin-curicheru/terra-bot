package entities.Air;

import fileio.CommandInput;
import lombok.Getter;

@Getter
public class MountainAir extends Air {
    private static final double MAX_SCORE = 78;
    private static final double OXYGEN_WEIGHT = 2.0;
    private static final double HUMIDITY_WEIGHT = 0.6;
    private static final double HIKER_PENALTY_WEIGHT = 0.1;
    private static final double ALTITUDE_DIVISOR = 1000.0;
    private static final double ALTITUDE_WEIGHT = 0.5;
    private static final double MAX_PERCENTAGE = 100.0;

    private final double altitude;
    private double peopleHiking = 0;

    public MountainAir(final String name, final double mass, final String type,
                       final double humidity, final double temperature,
                       final double oxygenLevel, final double altitude) {
        super(name, mass, type, humidity, temperature, oxygenLevel);
        this.altitude = altitude;
    }

    /**
     * Gets the maximum possible quality score for Mountain Air.
     *
     * @return The max score (78.0).
     */
    @Override
    public double getMaxScore() {
        return MAX_SCORE;
    }

    /**
     * Calculates the air quality score based on altitude-adjusted oxygen and humidity.
     * Applies a penalty based on the number of hikers.
     *
     * @return The calculated air quality score.
     */
    @Override
    public double airQualityScore() {
        double oxygenFactor = oxygenLevel - (altitude / ALTITUDE_DIVISOR * ALTITUDE_WEIGHT);
        double score = (oxygenFactor * OXYGEN_WEIGHT) + (humidity * HUMIDITY_WEIGHT);
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, score));
        double finalScore = Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;

        if (peopleHiking > 0) {
            finalScore -= peopleHiking * HIKER_PENALTY_WEIGHT;
        }

        return Math.max(0, Math.min(MAX_PERCENTAGE, finalScore));
    }

    /**
     * Updates the number of hikers based on the command input.
     *
     * @param commandInput The input command containing weather/hiker details.
     * @return True if the hiker count was updated, false otherwise.
     */
    @Override
    public boolean changeWeatherImpact(final CommandInput commandInput) {
        if (commandInput.getNumberOfHikers() != 0) {
            peopleHiking = commandInput.getNumberOfHikers();
            return true;
        }
        return false;
    }

    /**
     * Resets the number of hikers to zero.
     */
    @Override
    public void resetWeather() {
        peopleHiking = 0;
    }
}
