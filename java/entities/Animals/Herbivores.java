package entities.Animals;

public class Herbivores extends Animal {
    public Herbivores(String name, double mass, String type) {
        super(name, mass, type, State.HUNGRY);
    }

    @Override
    public double animal_possibility_to_attack() {
        return 85;
    }
}
