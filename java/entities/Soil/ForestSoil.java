package entities.Soil;

import lombok.Getter;

@Getter
public class ForestSoil extends Soil {
    private double leafLitter;

    public ForestSoil(String name, double mass, String type, double nitrogen, double waterRetention, double soilpH, double organicMatter, double leafLitter) {
        super(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter);
        this.leafLitter = leafLitter;
    }

    @Override
    public double soil_block() {
        return (waterRetention * 0.6 + leafLitter * 0.4) / 80 * 100;
    }

    @Override
    public double soil_quality() {
        double score = (nitrogen * 1.2) + (organicMatter * 2) + (waterRetention * 1.5) + (leafLitter * 0.3);
        double normalizeScore = Math.max(0, Math.min(100, score));
        return Math.round(normalizeScore * 100) / 100.0;
    }
}
