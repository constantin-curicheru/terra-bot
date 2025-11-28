package main;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
public class Robot {
    @Setter
    private int energyPoints;
    private int x;
    private int y;

    public Robot() {
        this.x = 0;
        this.y = 0;
    }

    public void dischargeFromScan() {
        this.energyPoints -= 7;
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
        Map map = simulation.getMap();
        int x_max = map.getX_max();
        int y_max = map.getY_max();
        ArrayList<ComparingSquare> adjacentSquare = new ArrayList<ComparingSquare>();

        // checking if adjacent squares are not out of bounds and putting them in List
        if (y + 1 < y_max) {
            Square upSquare = map.get_square(x, y + 1);
            ComparingSquare upSquareComp = new ComparingSquare(0, 1, upSquare);
            adjacentSquare.add(upSquareComp);
        }
        if (x + 1 < x_max) {
            Square rightSquare = map.get_square(x + 1, y);
            ComparingSquare rightSquareComp = new ComparingSquare(1, 0, rightSquare);
            adjacentSquare.add(rightSquareComp);
        }
        if (y - 1 >= 0) {
            Square downSquare = map.get_square(x, y - 1);
            ComparingSquare downSquareComp = new ComparingSquare(0, -1, downSquare);
            adjacentSquare.add(downSquareComp);
        }
        if (x - 1 >= 0) {
            Square leftSquare = map.get_square(x - 1, y);
            ComparingSquare leftSquareComp = new ComparingSquare(-1, 0, leftSquare);
            adjacentSquare.add(leftSquareComp);
        }

        return adjacentSquare;
    }

}
