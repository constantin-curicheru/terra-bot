package entities.Plant;

public class FloweringPlants extends Plant {
    @Override
    public double oxigen_from_plant() {
        return 6;
    }
    @Override
    public double plant_blocking() {
        return 0.9;
    }

    public FloweringPlants(String name, double mass, String type) {
        super(name, mass, type);
    }
}
