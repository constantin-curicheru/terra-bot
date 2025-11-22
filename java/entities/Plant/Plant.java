package entities.Plant;

import entities.Entity;

public abstract class Plant extends Entity {
    private double growth_rate;
    private Maturity maturity;

    public Plant(String name) {
        super(name);
        this.maturity = Maturity.YOUNG;
        this.growth_rate = 0.0;
    }

    public void updateMaturity() {
        if (this.growth_rate >= 1) {
            this.growth_rate = 0.0;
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
