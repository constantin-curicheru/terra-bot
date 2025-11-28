package entities.Plant;

import entities.Entity;
import lombok.Getter;
import lombok.Setter;

public abstract class Plant extends Entity {
    @Getter
    @Setter
    private double growth_level;
    private Maturity maturity;
    @Getter
    private boolean isDead;

    public Plant(String name, double mass, String type) {
        super(name, mass, type);
        this.maturity = Maturity.YOUNG;
        this.growth_level = 0.0;
        this.isDead = false;
    }

    public void grow() {
        this.growth_level += 0.2;
        updateMaturity();
    }

    public void updateMaturity() {
        if (this.growth_level >= 1) {
            this.growth_level = 0.0;
            switch (this.maturity) {
                case YOUNG:
                    this.maturity = Maturity.MATURE;
                    break;
                case MATURE:
                    this.maturity = Maturity.OLD;
                    break;
                case OLD:
                    this.maturity = Maturity.DEAD;
                    this.isDead = true;
                    break;
            }
        }
    }

    public abstract double oxygenFromPlant();
    public abstract double plantBlocking();

    public double calculateTotalOxygen() {
        return this.oxygenFromPlant() + this.maturity.oxygenFromMaturity;
    }
}
