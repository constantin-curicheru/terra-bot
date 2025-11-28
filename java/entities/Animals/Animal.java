package entities.Animals;

import entities.Entity;
import lombok.Getter;
import lombok.Setter;
import main.SimMap;
import main.Square;

import java.util.ArrayList;

public abstract class Animal extends Entity {
    @Setter
    @Getter
    private State state;

    public Animal(String name, double mass, String type, State state) {
        super(name, mass, type);
        this.state = state;
    }

    public void incMass(double mass) {
        this.mass += mass;
    }

    public abstract double animal_possibility_to_attack();

    public double animal_attack() {
        return (100 - this.animal_possibility_to_attack()) / 10.0;
    }
    //public abstract void feed();

    public void moveAnimal(SimMap simMap, int x, int y) {
        Square currSquare = simMap.get_square(x, y);

        Square nextSquare = getNextSquare(simMap, x, y);

        // changing animal position
        nextSquare.setAnimal(this);
        // TODO eat old animal
        currSquare.setAnimal(null);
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
