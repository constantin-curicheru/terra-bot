package entities.Plant;

public class Mosses extends Plant {
    private static final double OXYGEN_AMOUNT = 0.8;
    private static final double BLOCKING_FACTOR = 0.4;

    public Mosses(final String name, final double mass, final String type) {
        super(name, mass, type);
    }

    /**
     * Gets the base oxygen produced by Mosses.
     *
     * @return 0.8
     */
    @Override
    public double oxygenFromPlant() {
        return OXYGEN_AMOUNT;
    }

    /**
     * Gets the blocking factor for Mosses.
     *
     * @return 0.4
     */
    @Override
    public double plantBlocking() {
        return BLOCKING_FACTOR;
    }
}
