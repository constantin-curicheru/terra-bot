package entities.Soil;

public class GrasslandSoil extends Soil {
    private double rootDensity;

    public GrasslandSoil(String name, double mass, double nitrogen, double waterRetention, double soilpH, double organicMatter, double rootDensity) {
        super(name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.rootDensity = rootDensity;
    }

    @Override
    public double soil_block() {
        return ((50 - rootDensity) + waterRetention * 0.5) / 75 * 100;
    }

    @Override
    public double soil_quality() {
        return (nitrogen * 1.3) + (organicMatter * 1.5) + (rootDensity * 0.8);
    }
}
