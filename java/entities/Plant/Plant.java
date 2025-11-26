package entities.Plant;

import entities.Entity;
import lombok.Getter;

public abstract class Plant extends Entity {
    private double growth_level;
    private Maturity maturity;

    public Plant(String name, double mass, String type) {
        super(name, mass, type);
        this.maturity = Maturity.YOUNG;
        this.growth_level = 0.0;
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
                    break;
                case DEAD:
                    // TODO: remove plant from world
                    break;
            }
        }
    }

    public abstract double oxigen_from_plant();
    public abstract double plant_blocking();

    public double calculate_total_oxigen() {
        return this.oxigen_from_plant() + this.maturity.oxigen_from_maturity;
    }
}
