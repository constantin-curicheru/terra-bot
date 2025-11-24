package entities.Animals;

public class Herbivores extends Animal {
    public Herbivores(String name, double mass) {
        super(name, mass, State.HUNGRY);
    }

    @Override
    public double animal_attack() {
        return (100 - 85) / 10.0;
    }
}
