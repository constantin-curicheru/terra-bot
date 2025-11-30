package entities.Plant;

public class Algae extends Plant {
    private static final double OXYGEN_AMOUNT = 0.5;
    private static final double BLOCKING_FACTOR = 0.2;

    public Algae(final String name, final double mass, final String type) {
        super(name, mass, type);
    }

    /**
     * Gets the base oxygen produced by Algae.
     *
     * @return 0.5
     */
    @Override
    public double oxygenFromPlant() {
        return OXYGEN_AMOUNT;
    }

    /**
     * Gets the blocking factor for Algae.
     *
     * @return 0.2
     */
    @Override
    public double plantBlocking() {
        return BLOCKING_FACTOR;
    }
}
