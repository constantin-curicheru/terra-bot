package main;

import lombok.Getter;

@Getter
public class ComparingSquare {
    private final int xOffset;
    private final int yOffset;
    Square square;

    public ComparingSquare(int x, int y,  Square square) {
        this.xOffset = x;
        this.yOffset = y;
        this.square = square;
    }

}
