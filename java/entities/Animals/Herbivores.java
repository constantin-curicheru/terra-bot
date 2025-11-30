package entities.Animals;

public class Herbivores extends Animal {
    private static final double ATTACK_CHANCE = 85.0;

    public Herbivores(final String name, final double mass, final String type) {
        super(name, mass, type, State.HUNGRY);
    }

    /**
     * Determines the attack probability for a Herbivore.
     * Can be overridden by subclasses to define specific aggression levels.
     *
     * @return The attack probability percentage (85.0).
     */
    @Override
    public double animalPossibilityToAttack() {
        return ATTACK_CHANCE;
    }
}
