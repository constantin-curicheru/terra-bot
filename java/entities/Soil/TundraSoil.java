package entities.Soil;

public class TundraSoil extends Soil {
    private double permafrostDepth;

    public TundraSoil(String name) {
        super(name);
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
