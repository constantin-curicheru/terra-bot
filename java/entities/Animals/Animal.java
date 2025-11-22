package entities.Animals;

import entities.Entity;

public abstract class Animal extends Entity {
    private State state;

    public Animal(String name, double mass) {
        super(name, mass);
    }

    public abstract double animal_attack();
    //public abstract void feed();
}
