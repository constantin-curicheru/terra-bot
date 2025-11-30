package entities.Animals;

public class Detritivores extends Animal {
    private static final double ATTACK_CHANCE = 90.0;

    public Detritivores(final String name, final double mass, final String type) {
        super(name, mass, type, State.HUNGRY);
    }

    /**
     * Determines the attack probability for a Detritivore.
     * Can be overridden by subclasses to define specific aggression levels.
     *
     * @return The attack probability percentage (90.0).
     */
    @Override
    public double animalPossibilityToAttack() {
        return ATTACK_CHANCE;
    }
}
