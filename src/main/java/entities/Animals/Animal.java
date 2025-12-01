package entities.Animals;

import entities.Entity;
import entities.Soil.Soil;
import lombok.Getter;
import lombok.Setter;
import main.FeedingAnimals;
import main.SimMap;
import main.Square;

import java.util.ArrayList;
@Getter
@Setter
public abstract class Animal extends Entity {
    private static final double MAX_PERCENTAGE = 100.0;
    private static final double ATTACK_DIVISOR = 10.0;
    private static final int DIRECTIONS = 4;

    private State state;
    private double fecalOrganicMass;
    private int ateTimestamp;

    public Animal(final String name, final double mass, final String type, final State state) {
        super(name, mass, type);
        this.state = state;
        this.fecalOrganicMass = 0;
        this.ateTimestamp = 0;
    }

    /**
     * Abstract method to determine the animal's likelihood of attacking.
     *
     * @return The attack probability value.
     */
    public abstract double animalPossibilityToAttack();

    /**
     * Calculates the attack damage or threat level of the animal.
     *
     * @return The calculated attack value.
     */
    public double animalAttack() {
        return (MAX_PERCENTAGE - this.animalPossibilityToAttack()) / ATTACK_DIVISOR;
    }

    /**
     * Moves the animal to an adjacent square based on food/water availability.
     * Also handles feeding logic if a suitable target is found.
     *
     * @param simMap           The simulation map.
     * @param x                Current x-coordinate.
     * @param y                Current y-coordinate.
     * @param currentTimestamp The current simulation timestamp.
     */
    public void moveAnimal(final SimMap simMap, final int x,
                           final int y, final int currentTimestamp) {
        int scannedTimeDiff = currentTimestamp - this.getScannedTimestamp();
        if (ateTimestamp == currentTimestamp || scannedTimeDiff < 0 || scannedTimeDiff % 2 == 1) {
            return;
        }
        Square currSquare = simMap.getSquare(x, y);
        Square nextSquare = getNextSquare(simMap, x, y);

        new FeedingAnimals(currentTimestamp, currSquare, nextSquare).feedAnimal();

        nextSquare.setAnimal(this);
        currSquare.setAnimal(null);

        // Animal → Soil & Water & Plant
        Soil soil = nextSquare.getSoil();
        if (soil != null && (this.getState() == State.WELL_FED)) {
            int timestampDiff = currentTimestamp - this.getScannedTimestamp();
            // Make sure updates don't happen exactly when it was scanned
            if (timestampDiff > 0) {
                soil.incOrganicMatter(this.getFecalOrganicMass());
                this.setState(State.HUNGRY);
                this.setFecalOrganicMass(0.0);
            }
        }

        this.ateTimestamp = currentTimestamp;
    }

    private Square getNextSquare(final SimMap simMap, final int x, final int y) {
        Square nextSquare = null;
        ArrayList<Square> adjacentSquares = getAdjacentSquares(simMap, x, y);

        // Searching for squares with plant and water
        double bestQuality = 0;
        for (Square square : adjacentSquares) {
            if (square.hasPlant() && square.getPlant().isScanned()
                    && square.hasWater() && square.getWater().isScanned()) {
                double currQuality = square.getWater().waterQuality();
                if (currQuality > bestQuality) {
                    bestQuality = currQuality;
                    nextSquare = square;
                }
            }
        }
        if (nextSquare != null) {
            return nextSquare;
        }

        // Else searching for squares with plants
        for (Square square : adjacentSquares) {
            if (square.hasPlant() && square.getPlant().isScanned()) {
                return square;
            }
        }

        // Else searching for best quality water
        for (Square square : adjacentSquares) {
            if (square.hasWater() && square.getWater().isScanned()) {
                double currQuality = square.getWater().waterQuality();
                if (currQuality > bestQuality) {
                    bestQuality = currQuality;
                    nextSquare = square;
                }
            }
        }
        if (nextSquare != null) {
            return nextSquare;
        }

        // Else choose the first square
        return adjacentSquares.getFirst();

    }

    private ArrayList<Square> getAdjacentSquares(final SimMap simMap, final int x, final int y) {
        int[] dirX = {0, 1, 0, -1};
        int[] dirY = {1, 0, -1, 0};
        ArrayList<Square> adjacentSquares = new ArrayList<>();
        boolean isPredator = this.getType().equals("Carnivores")
                || this.getType().equals("Parasites");

        for (int i = 0; i < DIRECTIONS; i++) {
            Square nextSquare = simMap.getSquare(x + dirX[i], y + dirY[i]);
            if (nextSquare != null) {
                // If the next square has an animal and
                // the current one isn't a carnivore/parasite, skip it
                if (!isPredator && nextSquare.hasAnimal()) {
                    continue;
                }
                adjacentSquares.add(nextSquare);
            }
        }
        return adjacentSquares;
    }

}
