package entities.Plant;

public class GymnospermsPlants extends Plant {
    @Override
    public double oxygenFromPlant() {
        return 0;
    }
    @Override
    public double plantBlocking() {
        return 0.6;
    }

    public GymnospermsPlants(String name, double mass, String type) {
        super(name, mass, type);
    }
}
