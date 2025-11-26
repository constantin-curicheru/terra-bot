package entities.Air;

import lombok.Getter;

@Getter
public class TemperateAir extends Air {
    private static final double MAX_SCORE = 84;
    private double pollenLevel;

    public TemperateAir(String name, double mass, String type, double humidity, double temperature, double oxygenLevel, double pollenLevel) {
        super(name, mass, type, humidity, temperature, oxygenLevel);
        this.pollenLevel = pollenLevel;
    }

    @Override
    public double getMaxScore() {
        return MAX_SCORE;
    }

    @Override
    public double airQualityScore() {
        double score = (oxygenLevel * 2) + (humidity * 0.7) - (pollenLevel * 0.1);
        double normalizeScore = Math.max(0, Math.min(100, score));
        return Math.round(normalizeScore * 100) / 100.0;
    }
}
