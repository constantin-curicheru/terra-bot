package entities.Soil;

public class DesertSoil extends Soil {
    private double salinity;

    public DesertSoil(String name, double mass, double nitrogen, double waterRetention, double soilpH, double organicMatter, double salinity) {
        super(name, mass, nitrogen, waterRetention, soilpH, organicMatter);
        this.salinity = salinity;
    }

    @Override
    public double soil_block() {
        return (100 - waterRetention + salinity) / 100 * 100;
    }

    @Override
    public double soil_quality() {
        return (nitrogen * 0.5) + (waterRetention * 0.3) - (salinity * 2);
    }
}
