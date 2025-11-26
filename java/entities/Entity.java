package entities;

import lombok.Getter;

@Getter
public abstract class Entity {
    protected String name;
    protected double mass;
    protected String type;

    protected Entity(String name, double mass, String type) {
        this.name = name;
        this.mass = mass;
        this.type = type;
    }
}
