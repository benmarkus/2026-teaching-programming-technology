package pacman.model;

public class Pacman {
    private final int startRow;
    private final int startCol;
    private int row;
    private int col;
    private Direction direction = Direction.RIGHT;
    private boolean mouthOpen = true;

    public Pacman(int startRow, int startCol) {
        this.startRow = startRow;
        this.startCol = startCol;
        this.row = startRow;
        this.col = startCol;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public Direction getDirection() {
        return direction;
    }

    public void move(Direction direction) {
        this.direction = direction;
        row = direction.nextRow(row);
        col = direction.nextCol(col);
    }

    public void resetPosition() {
        row = startRow;
        col = startCol;
    }

    public boolean isMouthOpen() {
        return mouthOpen;
    }

    public void toggleMouth() {
        mouthOpen = !mouthOpen;
    }
}
