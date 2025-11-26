package entities.Animals;

public class Carnivores extends Animal {
    public Carnivores(String name, double mass, String type) {
        super(name, mass, type, State.HUNGRY);
    }

    @Override
    public double animal_possibility_to_attack(){
        return 30;
    }

}
