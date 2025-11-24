package entities.Animals;

public class Parasites extends Animal {
    public Parasites(String name, double mass) {
        super(name, mass, State.HUNGRY);
    }

    @Override
    public double animal_attack() {
        return (100 - 10) / 10.0;
    }
}
