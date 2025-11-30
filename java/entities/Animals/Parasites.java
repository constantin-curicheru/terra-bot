package entities.Animals;

public class Parasites extends Animal {
    private static final double ATTACK_CHANCE = 10.0;

    public Parasites(final String name, final double mass, final String type) {
        super(name, mass, type, State.HUNGRY);
    }

    /**
     * Determines the attack probability for a Parasite.
     * Can be overridden by subclasses to define specific aggression levels.
     *
     * @return The attack probability percentage (10.0).
     */
    @Override
    public double animalPossibilityToAttack() {
        return ATTACK_CHANCE;
    }
}
