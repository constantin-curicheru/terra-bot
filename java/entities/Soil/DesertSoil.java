package entities.Soil;

public class DesertSoil extends Soil {
    private double salinity;
    public DesertSoil(String name) {
        super(name);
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
