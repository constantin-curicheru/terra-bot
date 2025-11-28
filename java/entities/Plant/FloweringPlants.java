package entities.Plant;

public class FloweringPlants extends Plant {
    @Override
    public double oxygenFromPlant() {
        return 6;
    }
    @Override
    public double plantBlocking() {
        return 0.9;
    }

    public FloweringPlants(String name, double mass, String type) {
        super(name, mass, type);
    }
}
