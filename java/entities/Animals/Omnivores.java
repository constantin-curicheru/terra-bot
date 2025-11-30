package entities.Animals;

public class Omnivores extends Animal {
    private static final double ATTACK_CHANCE = 60.0;

    public Omnivores(final String name, final double mass, final String type) {
        super(name, mass, type, State.HUNGRY);
    }

    /**
     * Determines the attack probability for an Omnivore.
     * Can be overridden by subclasses to define specific aggression levels.
     *
     * @return The attack probability percentage (60.0).
     */
    @Override
    public double animalPossibilityToAttack() {
        return ATTACK_CHANCE;
    }
}
