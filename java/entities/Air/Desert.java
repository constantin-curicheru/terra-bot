package entities.Air;

public class Desert extends Air {
    private static final double MAX_SCORE = 65;
    private double dustParticles;

    public Desert(String name, double mass) {
        super(name, mass);

    }

    @Override
    public double getMaxScore() {
        return MAX_SCORE;
    }

    @Override
    public double airQualityScore() {
        double score = (oxygenLevel * 2) - (dustParticles * 0.2) - (temperature * 0.3);
        double normalizeScore = Math.max(0, Math.min(100, score));
        return Math.round(normalizeScore * 100) / 100.0;
    }
}
