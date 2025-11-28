package entities.Air;

import fileio.CommandInput;
import lombok.Getter;

@Getter
public class MountainAir extends Air {
    private static final double MAX_SCORE = 78;
    private double altitude;
    private double peopleHiking = 0;

    public MountainAir(String name, double mass, String type, double humidity, double temperature, double oxygenLevel, double altitude) {
        super(name, mass, type, humidity, temperature, oxygenLevel);
        this.altitude = altitude;
    }

    @Override
    public double getMaxScore() {
        return MAX_SCORE;
    }

    @Override
    public double airQualityScore() {
        double oxygenFactor = oxygenLevel - (altitude / 1000 * 0.5);
        double score = (oxygenFactor * 2) + (humidity * 0.6);
        double normalizeScore = Math.max(0, Math.min(100, score));
        double finalScore = Math.round(normalizeScore * 100) / 100.0;

        if (peopleHiking > 0) {
            finalScore -= peopleHiking * 0.1;
        }

        return finalScore;
    }

    @Override
    public boolean changeWeatherImpact(CommandInput commandInput) {
        if (commandInput.getNumberOfHikers() != 0) {
            peopleHiking = commandInput.getNumberOfHikers();
            return true;
        }
        return false;
    }

    @Override
    public void resetWeather() {
        peopleHiking = 0;
    }
}
