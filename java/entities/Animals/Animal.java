package entities.Animals;

import entities.Entity;
import main.ComparingSquare;
import main.Map;
import main.Robot;
import main.Square;

import java.util.ArrayList;

public abstract class Animal extends Entity {
    private State state;

    public Animal(String name, double mass, String type, State state) {
        super(name, mass, type);
        this.state = state;
    }

    public abstract double animal_possibility_to_attack();

    public double animal_attack() {
        return (100 - this.animal_possibility_to_attack()) / 10.0;
    }
    //public abstract void feed();

    public void moveAnimal(Map map, int x, int y) {
        Square currSquare = map.get_square(x, y);

        Square nextSquare = getNextSquare(map, x, y);

        // changing animal position
        if (nextSquare.getAnimals() != null) {
            nextSquare.getAnimals().removeFirst();
            nextSquare.getAnimals().addFirst(this);
            currSquare.getAnimals().removeFirst();
            System.out.println("Animal moved from " + x + y);
            return;
        }

        nextSquare.addEntity(this);
        currSquare.getAnimals().removeFirst();
        System.out.println("Animal moved from " + x + y);
    }

    private Square getNextSquare(Map map, int x, int y) {
        Square nextSquare = null;
        ArrayList<Square> adjacentSquares = getAdjacentSquares(map, x, y);

        // Searching for squares with plant and water
        double bestQuality = 0;
        for (Square square : adjacentSquares) {
            if (square.hasPlants() && square.hasWater()) {
                double currQuality = square.getWater().water_quality();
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
            if (square.hasPlants()) {
                return square;
            }
        }

        // Else searching for best quality water
        for (Square square : adjacentSquares) {
            if (square.hasWater()) {
                double currQuality = square.getWater().water_quality();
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

    private ArrayList<Square> getAdjacentSquares(Map map, int x, int y) {
        int[] dirX = {0, 1, 0, -1};
        int[] dirY = {1, 0, -1, 0};
        ArrayList<Square> adjacentSquares = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            if (map.get_square(x + dirX[i], y + dirY[i]) != null) {
                adjacentSquares.add(map.get_square(x + dirX[i], y + dirY[i]));
            }
        }
        return adjacentSquares;
    }

}
