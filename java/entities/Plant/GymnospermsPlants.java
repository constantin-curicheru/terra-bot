package entities.Plant;

public class GymnospermsPlants extends Plant {
    @Override
    public double oxigen_from_plant() {
        return 0;
    }
    @Override
    public double plant_blocking() {
        return 0.6;
    }

    public GymnospermsPlants(String name, double mass, String type) {
        super(name, mass, type);
    }
}
