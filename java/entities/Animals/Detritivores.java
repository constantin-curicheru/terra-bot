package entities.Animals;

public class Detritivores extends Animal {
    public Detritivores(String name, double mass) {
        super(name, mass, State.HUNGRY);
    }

    @Override
    public double animal_attack() {
        return (100 - 90) / 10.0;
    }
}
