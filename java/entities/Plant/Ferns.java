package entities.Plant;

public class Ferns extends Plant {
    @Override
    public double oxygenFromPlant() {
        return 0;
    }
    @Override
    public double plantBlocking() {
        return 0.3;
    }

    public Ferns(String name, double mass, String type) {
        super(name, mass, type);
    }
}
