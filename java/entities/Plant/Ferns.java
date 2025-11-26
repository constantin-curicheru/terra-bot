package entities.Plant;

public class Ferns extends Plant {
    @Override
    public double oxigen_from_plant() {
        return 0;
    }
    @Override
    public double plant_blocking() {
        return 0.3;
    }

    public Ferns(String name, double mass, String type) {
        super(name, mass, type);
    }
}
