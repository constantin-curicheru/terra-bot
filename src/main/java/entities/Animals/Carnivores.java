package entities.Animals;

public class Carnivores extends Animal {
    private static final double ATTACK_CHANCE = 30.0;

    public Carnivores(final String name, final double mass, final String type) {
        super(name, mass, type, State.HUNGRY);
    }

    /**
     * Determines the attack probability for a Carnivore.
     * Can be overridden by subclasses to define specific aggression levels.
     *
     * @return The attack probability percentage (30.0).
     */
    @Override
    public double animalPossibilityToAttack() {
        return ATTACK_CHANCE;
    }

}
