package entities.Soil;

import lombok.Getter;

@Getter
public class SwampSoil extends Soil {
    private double waterLogging;

    public SwampSoil(String name, double mass, String type, double nitrogen, double waterRetention, double soilpH, double organicMatter, double waterLogging) {
        super(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter);
        this.waterLogging = waterLogging;
    }

    @Override
    public double soil_block() {
        return waterLogging * 10;
    }

    @Override
    public double soil_quality() {
        double score = (nitrogen * 1.1) + (organicMatter * 2.2) - (waterLogging * 5);
        double normalizeScore = Math.max(0, Math.min(100, score));
        return Math.round(normalizeScore * 100) / 100.0;
    }
}
