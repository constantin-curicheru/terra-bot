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
    private State state;
    private double fecalOrganicMass;
    private int ateTimestamp;

    public Animal(String name, double mass, String type, State state) {
        super(name, mass, type);
        this.state = state;
        this.fecalOrganicMass = 0;
        this.ateTimestamp = 0;
    }

    public abstract double animal_possibility_to_attack();

    public double animal_attack() {
        return (100 - this.animal_possibility_to_attack()) / 10.0;
    }
    //public abstract void feed();

    public void moveAnimal(SimMap simMap, int x, int y, int currentTimestamp) {
        double scannedTimeDiff = currentTimestamp - this.getScannedTimestamp();
        if (ateTimestamp == currentTimestamp || scannedTimeDiff <= 0 || scannedTimeDiff % 2 == 1) {
            return;
        }
        Square currSquare = simMap.get_square(x, y);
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

    private Square getNextSquare(SimMap simMap, int x, int y) {
        Square nextSquare = null;
        ArrayList<Square> adjacentSquares = getAdjacentSquares(simMap, x, y);

        // Searching for squares with plant and water
        double bestQuality = 0;
        for (Square square : adjacentSquares) {
            if (square.hasPlant() && square.hasWater()) {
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
            if (square.hasPlant()) {
                return square;
            }
        }

        // Else searching for best quality water
        for (Square square : adjacentSquares) {
            if (square.hasWater()) {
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

    private ArrayList<Square> getAdjacentSquares(SimMap simMap, int x, int y) {
        int[] dirX = {0, 1, 0, -1};
        int[] dirY = {1, 0, -1, 0};
        ArrayList<Square> adjacentSquares = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            if (simMap.get_square(x + dirX[i], y + dirY[i]) != null) {
                adjacentSquares.add(simMap.get_square(x + dirX[i], y + dirY[i]));
            }
        }
        return adjacentSquares;
    }

}
