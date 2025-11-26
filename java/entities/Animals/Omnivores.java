package entities.Animals;

public class Omnivores extends Animal {
    public Omnivores(String name, double mass, String type) {
        super(name, mass, type, State.HUNGRY);
    }

    @Override
    public double animal_possibility_to_attack() {
        return 60;
    }
}
