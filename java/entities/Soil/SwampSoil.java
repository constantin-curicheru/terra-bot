package entities.Soil;

public class SwampSoil extends Soil {
    private double waterLogging;

    public SwampSoil(String name) {
        super(name);
    }

    @Override
    public double soil_block() {
        return waterLogging * 10;
    }

    @Override
    public double soil_quality() {
        return (nitrogen * 1.1) + (organicMatter * 2.2) - (waterLogging * 5);
    }
}
