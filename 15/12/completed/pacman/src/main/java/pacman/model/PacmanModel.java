package pacman.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PacmanModel {
    private static final int COIN_POINTS = 10;
    private static final int START_LIVES = 3;

    private final GameMap gameMap;
    private final Pacman pacman;
    private final List<Ghost> ghosts;

    private int score;
    private int lives;
    private Direction currentDirection = Direction.NONE;
    private Direction requestedDirection = Direction.NONE;

    public PacmanModel() {
        this.gameMap = new GameMap();
        this.pacman = new Pacman(1, 1);
        this.score = 0;
        this.lives = START_LIVES;

        ghosts = new ArrayList<>();
        ghosts.add(new Ghost(7, 8));
        ghosts.add(new Ghost(7, 9));
        ghosts.add(new Ghost(7, 10));
    }

    public GameMap getGameMap() {
        return gameMap;
    }

    public Pacman getPacman() {
        return pacman;
    }

    public List<Ghost> getGhosts() {
        return Collections.unmodifiableList(ghosts);
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public boolean isWon() {
        return !gameMap.hasCoins();
    }

    public boolean isGameOver() {
        return lives <= 0 || isWon();
    }

    public void requestDirection(Direction direction) {
        requestedDirection = direction;
    }

    public void stepPacman() {
        if (isGameOver()) return;

        if (canMove(requestedDirection)) currentDirection = requestedDirection;
        if (!canMove(currentDirection)) return;

        pacman.move(currentDirection);
        if (gameMap.collectCoin(pacman.getRow(), pacman.getCol())) {
            score += COIN_POINTS;
        }
        pacman.toggleMouth();

        checkCollision();
    }

    public void stepGhosts() {
        if (isGameOver()) return;

        ghosts.forEach(ghost -> ghost.move(gameMap));
        checkCollision();
    }

    private boolean canMove(Direction direction) {
        if (direction == Direction.NONE) return false;
        return gameMap.isWalkable(
                direction.nextRow(pacman.getRow()),
                direction.nextCol(pacman.getCol()));
    }

    private void checkCollision() {
        boolean caught = ghosts.stream()
                .anyMatch(ghost -> ghost.getRow() == pacman.getRow() && ghost.getCol() == pacman.getCol());
        if (caught) {
            loseLife();
        }
    }

    private void loseLife() {
        lives--;
        pacman.resetPosition();
        currentDirection = Direction.NONE;
        requestedDirection = Direction.NONE;
        ghosts.forEach(Ghost::resetPosition);
    }
}
