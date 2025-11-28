package main;

import entities.Entity;
import fileio.CommandInput;
import lombok.Getter;

public class SimMap {
    private Square[][] map;
    @Getter
    private int x_max;
    @Getter
    private int y_max;

    public SimMap(int x_max, int y_max) {
        this.x_max = x_max;
        this.y_max = y_max;
        this.map = new Square[x_max][y_max];

        for (int i = 0; i < x_max; i++) {
            for (int j = 0; j < y_max; j++) {
                map[i][j] = new Square();
            }
        }
    }

    public boolean changeWeather(CommandInput commandInput) {
        boolean weatherChanged = false;
        for (int i = 0; i < x_max; i++) {
            for (int j = 0; j < y_max; j++) {
                weatherChanged |= map[i][j].getAir().changeWeatherImpact(commandInput);
            }
        }
        return weatherChanged;
    }

    public void resetWeather() {
        for (int i = 0; i < x_max; i++) {
            for (int j = 0; j < y_max; j++) {
                map[i][j].getAir().resetWeather();
            }
        }
    }

    public Square get_square(int x, int y) {
        if (x < 0 || x >= map.length || y < 0 || y >= map[0].length) {
            return null;
        }
        return map[x][y];
    }

    public void add_entity(Entity entity, int x, int y) {
        if (x < 0 || x >= map.length || y < 0 || y >= map[0].length) {
            return;
        }
        map[x][y].addEntity(entity);
    }

    public void updateInteractions(int currentTimestamp) {
        for (int i = 0; i < x_max; i++) {
            for (int j = 0; j < y_max; j++) {
                map[i][j].solveInteractions(currentTimestamp);
            }
        }
    }

    public void updateAnimals(int currentTimestamp) {
        for (int i = 0; i < x_max; i++) {
            for (int j = 0; j < y_max; j++) {
                if (map[i][j].getAnimal() != null && map[i][j].getAnimal().isScanned()) {
                    map[i][j].getAnimal().moveAnimal(this, i, j, currentTimestamp);
                }
            }
        }
    }

}
