package entities.Animals;

public class Omnivores extends Animal {
    public Omnivores(String name, double mass) {
        super(name, mass, State.HUNGRY);
    }

    @Override
    public double animal_attack() {
        return (100 - 60) / 10.0;
    }
}
