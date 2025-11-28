package entities.Plant;

public class Algae extends Plant {
    @Override
    public double oxygenFromPlant() {
        return 0.5;
    }
    @Override
    public double plantBlocking() {
        return 0.2;
    }
    public Algae(String name, double mass, String type) {
        super(name, mass, type);
    }
}
