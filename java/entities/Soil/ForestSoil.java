package entities.Soil;

public class ForestSoil extends Soil {
    private double leafLitter;

    public ForestSoil(String name, double mass, double nitrogen, double waterRetention, double soilpH, double organicMatter, double leafLitter) {
        super(name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.leafLitter = leafLitter;
    }

    @Override
    public double soil_block() {
        return (waterRetention * 0.6 + leafLitter * 0.4) / 80 * 100;
    }

    @Override
    public double soil_quality() {
        return (nitrogen * 1.2) + (organicMatter * 2) + (waterRetention * 1.5) + (leafLitter * 0.3);
    }
}
