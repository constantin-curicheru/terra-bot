package main;

import entities.Entity;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Getter
public class Robot {
    @Setter
    private int energyPoints;
    private int x;
    private int y;
    private final Map<String, List<Entity>> inventory;
    private final Map<String, List<String>> database;

    public Robot() {
        this.x = 0;
        this.y = 0;
        this.inventory = new LinkedHashMap<>();
        this.database = new LinkedHashMap<>();
    }

    public void addEntityToInventory(Entity entity) {
        this.inventory.putIfAbsent(entity.getName(), new ArrayList<>());
        this.inventory.get(entity.getName()).add(entity);
    }

    public void addFactToDatabase(String entityName, String fact) {
        this.database.putIfAbsent(entityName, new ArrayList<>());
        this.database.get(entityName).add(fact);
    }

    public void discharge(int energyPoints) {
        this.energyPoints -= energyPoints;
    }

    public String moveRobot(Simulation simulation) {
        if (!simulation.isSimulationStarted()) {
            return "ERROR: Simulation not started. Cannot perform action";
        }

        // Getting the adjacent squares
        ArrayList<ComparingSquare> adjacentSquare = getComparingSquares(simulation);

        // Taking best as the first square
        ComparingSquare bestSquare = adjacentSquare.getFirst();
        double bestSquareScore = bestSquare.getSquare().getScore();

        // comparing scores between the adjacent squares
        for (ComparingSquare compSquare : adjacentSquare) {
            if (compSquare.getSquare().getScore() < bestSquareScore) {
                bestSquare = compSquare;
                bestSquareScore = compSquare.getSquare().getScore();
            }
        }

        if (this.energyPoints <= 0 || bestSquareScore > this.energyPoints) {
            return "ERROR: Not enough battery left. Cannot perform action";
        }
        this.x = this.x + bestSquare.getXOffset();
        this.y = this.y + bestSquare.getYOffset();
        this.energyPoints -= (int) bestSquareScore;
        return "The robot has successfully moved to position (" + this.x + ", " + this.y + ").";

    }

    private ArrayList<ComparingSquare> getComparingSquares(Simulation simulation) {
        SimMap simMap = simulation.getSimMap();
        int x_max = simMap.getX_max();
        int y_max = simMap.getY_max();
        ArrayList<ComparingSquare> adjacentSquare = new ArrayList<ComparingSquare>();

        // checking if adjacent squares are not out of bounds and putting them in List
        if (y + 1 < y_max) {
            Square upSquare = simMap.get_square(x, y + 1);
            ComparingSquare upSquareComp = new ComparingSquare(0, 1, upSquare);
            adjacentSquare.add(upSquareComp);
            System.out.println("UP " + upSquareComp.getSquare().getScore());
        }
        if (x + 1 < x_max) {
            Square rightSquare = simMap.get_square(x + 1, y);
            ComparingSquare rightSquareComp = new ComparingSquare(1, 0, rightSquare);
            adjacentSquare.add(rightSquareComp);
            System.out.println("RIGHT " + rightSquareComp.getSquare().getScore());
        }
        if (y - 1 >= 0) {
            Square downSquare = simMap.get_square(x, y - 1);
            ComparingSquare downSquareComp = new ComparingSquare(0, -1, downSquare);
            adjacentSquare.add(downSquareComp);
            System.out.println("DOWN " + downSquareComp.getSquare().getScore());
        }
        if (x - 1 >= 0) {
            Square leftSquare = simMap.get_square(x - 1, y);
            ComparingSquare leftSquareComp = new ComparingSquare(-1, 0, leftSquare);
            adjacentSquare.add(leftSquareComp);
            System.out.println("LEFT " + leftSquareComp.getSquare().getScore());
        }

        System.out.println("timestamp: " + simulation.getCurrentTimestamp());
        return adjacentSquare;
    }

}
