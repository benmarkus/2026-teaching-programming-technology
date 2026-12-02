package pacman.model;

import java.util.List;
import java.util.Random;

public class Ghost {
    private final int startRow, startCol;
    private final Random random = new Random();
    private int row, col;
    private boolean animationFrame = false;

    public Ghost(int row, int col) {
        this.row = row;
        this.col = col;
        this.startRow = row;
        this.startCol = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean getAnimationFrame() {
        return animationFrame;
    }

    public void move(GameMap gameMap) {
        List<Direction> validDirections = Direction.MOVES.stream()
                .filter(d -> gameMap.isWalkable(d.nextRow(row), d.nextCol(col)))
                .toList();

        if (validDirections.isEmpty()) {
            return;
        }

        Direction selected = validDirections.get(random.nextInt(validDirections.size()));
        row = selected.nextRow(row);
        col = selected.nextCol(col);

        animationFrame = !animationFrame;
    }

    public void resetPosition() {
        row = startRow;
        col = startCol;
    }
}
