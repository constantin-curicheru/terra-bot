package entities;

import lombok.Getter;
import lombok.Setter;

@Getter
public abstract class Entity {
    protected String name;
    protected double mass;
    protected String type;
    protected boolean isScanned = false;
    @Setter
    protected int scannedTimestamp = 0;

    protected Entity(String name, double mass, String type) {
        this.name = name;
        this.mass = mass;
        this.type = type;
    }

    public void scan() {
        this.isScanned = true;
    }

    public void decMass(double mass) {
        this.mass -= mass;
        if (this.mass <= 0) {
            this.mass = 0;
        }
    }

    public void incMass(double mass) {
        this.mass += mass;
    }
}
