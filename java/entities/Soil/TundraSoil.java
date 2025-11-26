package entities.Soil;

import lombok.Getter;

@Getter
public class TundraSoil extends Soil {
    private double permafrostDepth;

    public TundraSoil(String name, double mass, String type, double nitrogen, double waterRetention, double soilpH, double organicMatter, double permafrostDepth) {
        super(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter);
        this.permafrostDepth = permafrostDepth;
    }

    @Override
    public double soil_block() {
        return (50 - permafrostDepth) / 50 * 100;
    }

    @Override
    public double soil_quality() {
        double score = (nitrogen * 0.7) + (organicMatter * 0.5) - (permafrostDepth * 1.5);
        double normalizeScore = Math.max(0, Math.min(100, score));
        return Math.round(normalizeScore * 100) / 100.0;
    }
}
