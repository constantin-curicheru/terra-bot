package entities.Air;

public class Polar extends Air {
    private static final double MAX_SCORE = 142;
    private double iceCrystalConcentration;

    public Polar(String name, double mass) {
        super(name, mass);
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
