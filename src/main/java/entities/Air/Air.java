package entities.Air;

import entities.Entity;
import fileio.CommandInput;
import lombok.Getter;

@Getter
public abstract class Air extends Entity {
    private static final double MAX_PERCENTAGE = 100.0;
    private static final double GOOD_THRESHOLD = 70.0;
    private static final double MODERATE_THRESHOLD = 40.0;
    private static final double TOXICITY_THRESHOLD = 0.8;

    protected double humidity;
    protected double temperature;
    protected double oxygenLevel;

    public Air(final String name, final double mass, final String type,
               final double humidity, final double temperature, final double oxygenLevel) {
        super(name, mass, type);
        this.humidity = humidity;
        this.temperature = temperature;
        this.oxygenLevel = oxygenLevel;
    }

    /**
     * Gets the oxygen level rounded to two decimal places.
     *
     * @return The rounded oxygen level.
     */
    public double getOxygenLevel() {
        return Math.round(oxygenLevel * MAX_PERCENTAGE) / MAX_PERCENTAGE;
    }

    /**
     * Gets the humidity level, normalized between 0 and 100 and rounded.
     *
     * @return The normalized humidity level.
     */
    public double getHumidity() {
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, humidity));
        return Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;
    }

    /**
     * Increases the humidity by a specified amount.
     *
     * @param humidityAmount The amount to increase humidity by.
     */
    public void incHumidity(final double humidityAmount) {
        this.humidity += humidityAmount;
    }

    /**
     * Increases the oxygen level by a specified amount.
     *
     * @param oxygenAmount The amount to increase oxygen by.
     */
    public void incOxygenLevel(final double oxygenAmount) {
        this.oxygenLevel += oxygenAmount;
    }

    /**
     * Gets the maximum possible quality score for this air type.
     *
     * @return The max score.
     */
    public abstract double getMaxScore();

    /**
     * Calculates the current air quality score.
     *
     * @return The air quality score.
     */
    public abstract double airQualityScore();

    /**
     * Applies weather changes based on command input.
     *
     * @param commandInput The input command containing weather details.
     * @return True if the weather was changed, false otherwise.
     */
    public abstract boolean changeWeatherImpact(CommandInput commandInput);

    /**
     * Resets any temporary weather effects.
     */
    public abstract void resetWeather();

    /**
     * Calculates the toxicity score of the air.
     *
     * @return The toxicity score (0-100).
     */
    public double airToxicity() {
        double qualityScore = airQualityScore();
        double maxScore = getMaxScore();
        double toxicityAQ = MAX_PERCENTAGE * (1 - qualityScore / maxScore);
        double normalizeScore = Math.max(0, Math.min(MAX_PERCENTAGE, toxicityAQ));

        return Math.round(normalizeScore * MAX_PERCENTAGE) / MAX_PERCENTAGE;
    }

    /**
     * Determines if the air is considered toxic.
     *
     * @return True if toxic, false otherwise.
     */
    public boolean isAirToxic() {
        double qualityScore = airQualityScore();
        double maxScore = getMaxScore();
        double toxicityAQ = MAX_PERCENTAGE * (1 - qualityScore / maxScore);

        return toxicityAQ > (TOXICITY_THRESHOLD * maxScore);
    }

    /**
     * Gets a qualitative description of the air quality.
     *
     * @return "good", "moderate", or "poor".
     */
    public String getAirQuality() {
        double airQuality = airQualityScore();
        if (airQuality >= GOOD_THRESHOLD) {
            return "good";
        } else if (airQuality >= MODERATE_THRESHOLD) {
            return "moderate";
        } else {
            return "poor";
        }
    }
 }
