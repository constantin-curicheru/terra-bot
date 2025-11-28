package entities.Plant;

public class Mosses extends Plant {
    @Override
    public double oxygenFromPlant() {
        return 0.8;
    }
    @Override
    public double plantBlocking() {
        return 0.4;
    }

    public Mosses(String name, double mass, String type) {
        super(name, mass, type);
    }
}
