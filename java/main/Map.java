package main;

import entities.Entity;
import lombok.Getter;

public class Map {
    private Square[][] map;
    @Getter
    private int x_max;
    @Getter
    private int y_max;

    public Map(int x_max, int y_max) {
        this.x_max = x_max;
        this.y_max = y_max;
        this.map = new Square[x_max][y_max];

        for (int i = 0; i < x_max; i++) {
            for (int j = 0; j < y_max; j++) {
                map[i][j] = new Square();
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

    public void updateAnimals() {
        for (int i = 0; i < x_max; i++) {
            for (int j = 0; j < y_max; j++) {
                if (map[i][j].getAnimals() != null) {
                    map[i][j].getAnimals().getFirst().moveAnimal(this, i, j);
                }
            }
        }
    }

}
