package entities.Air;

public class Mountain extends Air {
    private static final double MAX_SCORE = 78;
    private double altitude;

    public Mountain(String name, double mass) {
        super(name, mass);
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
        return Math.round(normalizeScore * 100) / 100.0;
    }
}
