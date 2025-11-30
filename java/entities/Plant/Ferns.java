package entities.Plant;

public class Ferns extends Plant {
    private static final double OXYGEN_AMOUNT = 0.0;
    private static final double BLOCKING_FACTOR = 0.3;

    public Ferns(final String name, final double mass, final String type) {
        super(name, mass, type);
    }

    /**
     * Gets the base oxygen produced by Ferns.
     *
     * @return 0.0
     */
    @Override
    public double oxygenFromPlant() {
        return OXYGEN_AMOUNT;
    }

    /**
     * Gets the blocking factor for Ferns.
     *
     * @return 0.3
     */
    @Override
    public double plantBlocking() {
        return BLOCKING_FACTOR;
    }
}
