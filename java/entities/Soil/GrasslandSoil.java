package entities.Soil;

import lombok.Getter;

@Getter
public class GrasslandSoil extends Soil {
    private double rootDensity;

    public GrasslandSoil(String name, double mass, String type, double nitrogen, double waterRetention, double soilpH, double organicMatter, double rootDensity) {
        super(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter);
        this.rootDensity = rootDensity;
    }

    @Override
    public double soil_block() {
        return ((50 - rootDensity) + waterRetention * 0.5) / 75 * 100;
    }

    @Override
    public double soil_quality() {
        double score = (nitrogen * 1.3) + (organicMatter * 1.5) + (rootDensity * 0.8);
        double normalizeScore = Math.max(0, Math.min(100, score));
        return Math.round(normalizeScore * 100) / 100.0;
    }
}
