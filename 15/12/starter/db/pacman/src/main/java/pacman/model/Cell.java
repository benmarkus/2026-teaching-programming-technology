package pacman.model;

public enum Cell {
    WALL,
    EMPTY,
    COIN;

    public static Cell fromChar(char c) {
        return switch (c) {
            case '#' -> WALL;
            case '.' -> COIN;
            case ' ' -> EMPTY;
            default -> throw new IllegalArgumentException("Unknown cell: " + c);
        };
    }
}
