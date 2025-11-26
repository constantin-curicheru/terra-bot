package entities.Plant;

public class Mosses extends Plant {
    @Override
    public double oxigen_from_plant() {
        return 0.8;
    }
    @Override
    public double plant_blocking() {
        return 0.4;
    }

    public Mosses(String name, double mass, String type) {
        super(name, mass, type);
    }
}
