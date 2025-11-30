package main;

import lombok.Getter;

@Getter
public class ComparingSquare {
    private final int xOffset;
    private final int yOffset;
    private final Square square;

    /**
     * Constructs a new ComparingSquare.
     *
     * @param x      The x-offset relative to the current position.
     * @param y      The y-offset relative to the current position.
     * @param square The actual Square object at this offset.
     */
    public ComparingSquare(final int x, final int y, final Square square) {
        this.xOffset = x;
        this.yOffset = y;
        this.square = square;
    }

}
