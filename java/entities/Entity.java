package entities;

public abstract class Entity {
    protected String name;
    protected double mass;

    protected Entity(String name, double mass) {
        this.name = name;
        this.mass = mass;
    }
}
