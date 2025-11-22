package entities;

public abstract class Entity {
    protected String name;
    protected double mass;

    public Entity(String name, double mass) {
        this.name = name;
        this.mass = mass;
    }

    public Entity(String name) {
        this.name = name;
        this.mass = 0;
    }
}
