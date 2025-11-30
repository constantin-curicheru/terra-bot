package main;

import entities.Entity;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    /**
     * Adds an entity to the robot's inventory.
     *
     * @param entity The entity to be added.
     */
    public void addEntityToInventory(final Entity entity) {
        this.inventory.putIfAbsent(entity.getName(), new ArrayList<>());
        this.inventory.get(entity.getName()).add(entity);
    }

    /**
     * Adds a fact about an entity to the robot's database.
     *
     * @param entityName The name of the entity.
     * @param fact       The fact string to record.
     */
    public void addFactToDatabase(final String entityName, final String fact) {
        this.database.putIfAbsent(entityName, new ArrayList<>());
        this.database.get(entityName).add(fact);
    }

    /**
     * Reduces the robot's energy points.
     *
     * @param energyPointsDischarge The amount of energy to discharge.
     */
    public void discharge(final int energyPointsDischarge) {
        this.energyPoints -= energyPointsDischarge;
    }

    /**
     * Moves the robot to the most favorable adjacent square.
     * Calculates movement cost and checks against available energy.
     *
     * @param simulation The current simulation state.
     * @return A message describing the result of the move action.
     */
    public String moveRobot(final Simulation simulation) {
        if (!simulation.isStarted()) {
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

    private ArrayList<ComparingSquare> getComparingSquares(final Simulation simulation) {
        SimMap simMap = simulation.getSimMap();
        int xMax = simMap.getXMax();
        int yMax = simMap.getYMax();
        ArrayList<ComparingSquare> adjacentSquare = new ArrayList<>();

        // checking if adjacent squares are not out of bounds and putting them in List
        if (y + 1 < xMax) {
            Square upSquare = simMap.getSquare(x, y + 1);
            ComparingSquare upSquareComp = new ComparingSquare(0, 1, upSquare);
            adjacentSquare.add(upSquareComp);
        }
        if (x + 1 < yMax) {
            Square rightSquare = simMap.getSquare(x + 1, y);
            ComparingSquare rightSquareComp = new ComparingSquare(1, 0, rightSquare);
            adjacentSquare.add(rightSquareComp);
        }
        if (y - 1 >= 0) {
            Square downSquare = simMap.getSquare(x, y - 1);
            ComparingSquare downSquareComp = new ComparingSquare(0, -1, downSquare);
            adjacentSquare.add(downSquareComp);
        }
        if (x - 1 >= 0) {
            Square leftSquare = simMap.getSquare(x - 1, y);
            ComparingSquare leftSquareComp = new ComparingSquare(-1, 0, leftSquare);
            adjacentSquare.add(leftSquareComp);
        }

        return adjacentSquare;
    }

}
