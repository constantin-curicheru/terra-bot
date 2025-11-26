package entities.Air;

import lombok.Getter;

@Getter
public class TropicalAir extends Air {
    private static final double MAX_SCORE = 82;
    private double co2Level;

    public TropicalAir(String name, double mass, String type, double humidity, double temperature, double oxygenLevel, double co2Level) {
        super(name, mass, type,humidity, temperature, oxygenLevel);
        this.co2Level = co2Level;
    }

    @Override
    public double getMaxScore() {
        return MAX_SCORE;
    }

    @Override
    public double airQualityScore() {
        double score = (oxygenLevel * 2) + (humidity * 0.5) - (co2Level * 0.01);
        double normalizeScore = Math.max(0, Math.min(100, score));
        return Math.round(normalizeScore * 100) / 100.0;
    }
}
