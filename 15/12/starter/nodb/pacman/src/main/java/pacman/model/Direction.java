package pacman.model;

import java.util.List;

public enum Direction {
    UP(-1, 0),
    DOWN(1, 0),
    LEFT(0, -1),
    RIGHT(0, 1),
    NONE(0, 0);

    public static final List<Direction> MOVES = List.of(UP, DOWN, LEFT, RIGHT);

    private final int rowDelta;
    private final int colDelta;

    Direction(int rowDelta, int colDelta) {
        this.rowDelta = rowDelta;
        this.colDelta = colDelta;
    }

    public int nextRow(int row) {
        return row + rowDelta;
    }

    public int nextCol(int col) {
        return col + colDelta;
    }
}
