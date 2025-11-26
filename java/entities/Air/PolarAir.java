package entities.Air;

import lombok.Getter;

@Getter
public class PolarAir extends Air {
    private static final double MAX_SCORE = 142;
    private double iceCrystalConcentration;

    public PolarAir(String name, double mass, String type, double humidity, double temperature, double oxygenLevel, double iceCrystalConcentration) {
        super(name, mass, type, humidity, temperature, oxygenLevel);
        this.iceCrystalConcentration = iceCrystalConcentration;
    }

    @Override
    public double getMaxScore() {
        return MAX_SCORE;
    }

    @Override
    public double airQualityScore() {
        double score = (oxygenLevel * 2) + (100 - Math.abs(temperature))
                - (iceCrystalConcentration * 0.05);
        double normalizeScore = Math.max(0, Math.min(100, score));
        return Math.round(normalizeScore * 100) / 100.0;
    }
}
