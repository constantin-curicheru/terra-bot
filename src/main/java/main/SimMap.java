package main;

import entities.Entity;
import fileio.CommandInput;
import lombok.Getter;

public class SimMap {
    private final Square[][] map;
    @Getter
    private int xMax;
    @Getter

    private int yMax;

    public SimMap(final int xMax, final int yMax) {
        this.xMax = xMax;
        this.yMax = yMax;
        this.map = new Square[xMax][yMax];

        for (int i = 0; i < xMax; i++) {
            for (int j = 0; j < yMax; j++) {
                map[i][j] = new Square();
            }
        }
    }

    /**
     * Updates the weather conditions across the entire map based on input commands.
     *
     * @param commandInput The command containing weather change details.
     * @return true if the weather was successfully changed, false otherwise.
     */
    public boolean changeWeather(final CommandInput commandInput) {
        boolean weatherChanged = false;
        for (int i = 0; i < xMax; i++) {
            for (int j = 0; j < yMax; j++) {
                weatherChanged |= map[i][j].getAir().changeWeatherImpact(commandInput);
            }
        }
        return weatherChanged;
    }

    /**
     * Resets the weather conditions for all squares in the map.
     */
    public void resetWeather() {
        for (int i = 0; i < xMax; i++) {
            for (int j = 0; j < yMax; j++) {
                map[i][j].getAir().resetWeather();
            }
        }
    }

    /**
     * Retrieves a specific square from the map coordinates.
     *
     * @param x The x-coordinate.
     * @param y The y-coordinate.
     * @return The Square object at (x, y), or null if out of bounds.
     */
    public Square getSquare(final int x, final int y) {
        if (x < 0 || x >= map.length || y < 0 || y >= map[0].length) {
            return null;
        }
        return map[x][y];
    }

    /**
     * Adds an entity to a specific location on the map.
     *
     * @param entity The entity to add.
     * @param x      The x-coordinate.
     * @param y      The y-coordinate.
     */
    public void addEntity(final Entity entity, final int x, final int y) {
        if (x < 0 || x >= map.length || y < 0 || y >= map[0].length) {
            return;
        }
        map[x][y].addEntity(entity);
    }

    /**
     * Triggers interaction resolution for all squares on the map.
     *
     * @param currentTimestamp The current time of the simulation.
     */
    public void updateInteractions(final int currentTimestamp) {
        for (int i = 0; i < xMax; i++) {
            for (int j = 0; j < yMax; j++) {
                map[i][j].solveInteractions(currentTimestamp);
            }
        }
    }

    /**
     * Updates the state and position of animals on the map.
     *
     * @param currentTimestamp The current time of the simulation.
     */
    public void updateAnimals(final int currentTimestamp) {
        for (int i = 0; i < xMax; i++) {
            for (int j = 0; j < yMax; j++) {
                if (map[i][j].getAnimal() != null && map[i][j].getAnimal().isScanned()) {
                    map[i][j].getAnimal().moveAnimal(this, i, j, currentTimestamp);
                }
            }
        }
    }

}
