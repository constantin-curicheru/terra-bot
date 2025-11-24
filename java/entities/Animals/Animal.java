package entities.Animals;

import entities.Entity;

public abstract class Animal extends Entity {
    private State state;

    public Animal(String name, double mass, State state) {
        super(name, mass);
        this.state = state;
    }

    public abstract double animal_attack();
    //public abstract void feed();
}
