package entities.Air;

import entities.Entity;
import fileio.CommandInput;
import lombok.Getter;

@Getter
public abstract class Air extends Entity {
    protected double humidity;
    protected double temperature;
    protected double oxygenLevel;

    public Air(String name, double mass, String type, double humidity, double temperature, double oxygenLevel) {
        super(name, mass, type);
        this.humidity = humidity;
        this.temperature = temperature;
        this.oxygenLevel = oxygenLevel;
    }

    public double getOxygenLevel() {
        double normalizeScore = Math.max(0, Math.min(100, oxygenLevel));
        return Math.round(normalizeScore * 100.0) / 100.0;
    }

    public double getHumidity() {
        double normalizeScore = Math.max(0, Math.min(100, humidity));
        return Math.round(normalizeScore * 100.0) / 100.0;
    }

    public void incHumidity() {
        this.humidity += 0.1;
    }

    public void incOxygenLevel(double oxygen) {
        this.oxygenLevel += oxygen;
    }

    public abstract double getMaxScore();
    public abstract double airQualityScore();
    public abstract void changeWeatherImpact(CommandInput commandInput);
    public abstract void resetWeather();

    public double airToxicity() {
        double qualityScore = airQualityScore();
        double maxScore = getMaxScore();
        double toxicityAQ = 100 * (1 - qualityScore / maxScore);
        double normalizeScore = Math.max(0, Math.min(100, toxicityAQ));

        return Math.round(normalizeScore * 100.0) / 100.0;
    }

    public boolean isAirToxic() {
        double qualityScore = airQualityScore();
        double maxScore = getMaxScore();
        double toxicityAQ = 100 * (1 - qualityScore / maxScore);

        return toxicityAQ > (0.8 * maxScore);
    }

    public String getAirQuality() {
        double airQuality = airQualityScore();
        if (airQuality >= 70) {
            return "good";
        } else if (airQuality >= 40) {
            return "moderate";
        } else {
            return "poor";
        }
    }
 }
