package entities.Soil;

public class TundraSoil extends Soil {
    private double permafrostDepth;

    public TundraSoil(String name, double mass, double nitrogen, double waterRetention, double soilpH, double organicMatter, double permafrostDepth) {
        super(name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.permafrostDepth = permafrostDepth;
    }

    @Override
    public double soil_block() {
        return (50 - permafrostDepth) / 50 * 100;
    }

    @Override
    public double soil_quality() {
        return (nitrogen * 0.7) + (organicMatter * 0.5) - (permafrostDepth * 1.5);
    }
}
