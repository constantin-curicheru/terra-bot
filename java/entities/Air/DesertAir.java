package entities.Air;

import fileio.CommandInput;
import lombok.Getter;

@Getter
public class DesertAir extends Air {
    private static final double MAX_SCORE = 65;
    private double dustParticles;
    private boolean isStorm = false;

    public DesertAir(String name, double mass, String type, double humidity, double temperature, double oxygenLevel, double dustParticles) {
        super(name, mass, type, humidity, temperature, oxygenLevel);
        this.dustParticles = dustParticles;
    }

    @Override
    public double getMaxScore() {
        return MAX_SCORE;
    }

    @Override
    public double airQualityScore() {
        double score = (oxygenLevel * 2) - (dustParticles * 0.2) - (temperature * 0.3);
        double normalizeScore = Math.max(0, Math.min(100, score));
        double finalScore = Math.round(normalizeScore * 100) / 100.0;

        if (isStorm) {
            finalScore -= 30;
        }
        return finalScore;
    }

    @Override
    public boolean changeWeatherImpact(CommandInput commandInput) {
        if (commandInput.isDesertStorm()) {
            isStorm = true;
            return true;
        }
        return false;
    }

    @Override
    public void resetWeather() {
        isStorm = false;
    }
}
