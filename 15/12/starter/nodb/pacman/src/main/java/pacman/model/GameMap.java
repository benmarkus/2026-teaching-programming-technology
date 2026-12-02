package pacman.model;

import java.util.Arrays;

public class GameMap {
    private static final int TILE_SIZE = 30;

    private static final String[] LAYOUT = {
            "###################",
            "#.......#.........#",
            "#.###.#.#.#.###.#.#",
            "#...#.#...#.#...#.#",
            "###.#.###.#.#.###.#",
            "#.......#...#.....#",
            "#.#####.###.#.###.#",
            "#.....#.......#...#",
            "#####.###.###.###.#",
            "#...#...#...#...#.#",
            "#.#.###.###.###.#.#",
            "#.#.............#.#",
            "#.#######.#######.#",
            "#.................#",
            "###################"
    };

    private final Cell[][] map;

    public GameMap() {
        map = Arrays.stream(LAYOUT)
                .map(line -> line.chars().mapToObj(c -> Cell.fromChar((char) c)).toArray(Cell[]::new))
                .toArray(Cell[][]::new);
    }

    public boolean collectCoin(int row, int col) {
        if (map[row][col] == Cell.COIN) {
            map[row][col] = Cell.EMPTY;
            return true;
        }
        return false;
    }

    public boolean hasCoins() {
        return Arrays.stream(map)
                .flatMap(Arrays::stream)
                .anyMatch(cell -> cell == Cell.COIN);
    }

    public boolean isWalkable(int row, int col) {
        return row >= 0 && row < getRows() && col >= 0 && col < getCols() && map[row][col] != Cell.WALL;
    }

    public Cell getCell(int row, int col) {
        return map[row][col];
    }

    public int getTileSize() {
        return TILE_SIZE;
    }

    public int getRows() {
        return map.length;
    }

    public int getCols() {
        return map[0].length;
    }
}
