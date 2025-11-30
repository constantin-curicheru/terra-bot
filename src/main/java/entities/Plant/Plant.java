package entities.Plant;

import entities.Entity;
import lombok.Getter;
import lombok.Setter;

public abstract class Plant extends Entity {
    private static final double GROWTH_INCREMENT = 0.2;
    private static final double MATURITY_THRESHOLD = 1.0;

    @Getter
    @Setter
    private double growthLevel;
    private Maturity maturity;
    @Getter
    private boolean isDead;

    public Plant(final String name, final double mass, final String type) {
        super(name, mass, type);
        this.maturity = Maturity.YOUNG;
        this.growthLevel = 0.0;
        this.isDead = false;
    }

    /**
     * Simulates plant growth.
     * Increases growth level and updates maturity if a threshold is reached.
     */
    public void grow() {
        this.growthLevel += GROWTH_INCREMENT;
        updateMaturity();
    }

    /**
     * Updates the maturity stage based on the current growth level.
     * Cycles through YOUNG -> MATURE -> OLD -> DEAD.
     */
    public void updateMaturity() {
        if (this.growthLevel >= MATURITY_THRESHOLD) {
            this.growthLevel = 0.0;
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
                default:
                    break;
            }
        }
    }

    /**
     * Gets the base oxygen production of the specific plant type.
     *
     * @return The base oxygen value.
     */
    public abstract double oxygenFromPlant();

    /**
     * Gets the blocking factor of the plant (how hard it is to traverse).
     *
     * @return The blocking score.
     */
    public abstract double plantBlocking();

    /**
     * Calculates the total oxygen produced by the plant.
     * Combines base plant oxygen with maturity-based oxygen.
     *
     * @return The total oxygen production.
     */
    public double calculateTotalOxygen() {
        return this.oxygenFromPlant() + this.maturity.getOxygenFromMaturity();
    }
}
