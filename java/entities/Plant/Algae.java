package entities.Plant;

public class Algae extends Plant {
    @Override
    public double oxigen_from_plant() {
        return 0.5;
    }
    @Override
    public double plant_blocking() {
        return 0.2;
    }
    public Algae(String name, double mass, String type) {
        super(name, mass, type);
    }
}
