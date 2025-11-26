package entities.Soil;

import lombok.Getter;

@Getter
public class DesertSoil extends Soil {
    private double salinity;

    public DesertSoil(String name, double mass, String type, double nitrogen, double waterRetention, double soilpH, double organicMatter, double salinity) {
        super(name, mass, type, nitrogen, waterRetention, soilpH, organicMatter);
        this.salinity = salinity;
    }

    @Override
    public double soil_block() {
        return (100 - waterRetention + salinity) / 100 * 100;
    }

    @Override
    public double soil_quality() {
        double score = (nitrogen * 0.5) + (waterRetention * 0.3) - (salinity * 2);
        double normalizeScore = Math.max(0, Math.min(100, score));
        return Math.round(normalizeScore * 100) / 100.0;
    }
}
