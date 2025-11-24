package main;

import lombok.Getter;
import lombok.Setter;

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

}
