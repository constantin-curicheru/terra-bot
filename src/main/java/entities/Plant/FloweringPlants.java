package entities.Plant;

public class FloweringPlants extends Plant {
    private static final double OXYGEN_AMOUNT = 6.0;
    private static final double BLOCKING_FACTOR = 0.9;

    public FloweringPlants(final String name, final double mass, final String type) {
        super(name, mass, type);
    }

    /**
     * Gets the base oxygen produced by Flowering Plants.
     *
     * @return 6.0
     */
    @Override
    public double oxygenFromPlant() {
        return OXYGEN_AMOUNT;
    }

    /**
     * Gets the blocking factor for Flowering Plants.
     *
     * @return 0.9
     */
    @Override
    public double plantBlocking() {
        return BLOCKING_FACTOR;
    }
}
