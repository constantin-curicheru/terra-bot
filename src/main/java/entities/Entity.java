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

    protected Entity(final String name, final double mass, final String type) {
        this.name = name;
        this.mass = mass;
        this.type = type;
    }

    /**
     * Marks the entity as scanned by the robot.
     */
    public void scan() {
        this.isScanned = true;
    }

    /**
     * Decreases the mass of the entity by a specific amount.
     * Ensures the mass does not drop below zero.
     *
     * @param massAmount The amount of mass to remove.
     */
    public void decMass(final double massAmount) {
        this.mass -= massAmount;
        if (this.mass <= 0) {
            this.mass = 0;
        }
    }

    /**
     * Increases the mass of the entity by a specific amount.
     *
     * @param massAmount The amount of mass to add.
     */
    public void incMass(final double massAmount) {
        this.mass += massAmount;
    }
}
