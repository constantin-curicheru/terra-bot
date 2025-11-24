package entities.Animals;

public class Carnivores extends Animal {
    public Carnivores(String name, double mass) {
        super(name, mass, State.HUNGRY);
    }

    @Override
    public double animal_attack() {
        return (100 - 30) / 10.0;
    }

}
