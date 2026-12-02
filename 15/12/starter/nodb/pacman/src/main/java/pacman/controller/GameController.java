package pacman.controller;

import pacman.model.PacmanModel;
import pacman.view.GameView;

public class GameController {
    private static final int PACMAN_DELAY = 140;
    private static final int GHOST_DELAY = 350;

    private final PacmanModel model;
    private final GameView gameView;
    // TODO: a timer for Pacman and one for the ghosts
    private boolean gameEnded = false;

    public GameController(PacmanModel model, GameView gameView) {
        this.model = model;
        this.gameView = gameView;

        // TODO: create the timers: every PACMAN_DELAY ms tick(model::stepPacman),
        //       every GHOST_DELAY ms tick(model::stepGhosts)

        setupControls();

        // TODO: start the timers
    }

    private void setupControls() {
        // TODO: bind the arrow keys so that they request the matching Direction from the model
    }

    private void tick(Runnable step) {
        if (gameEnded)
            return;

        step.run();
        gameView.refresh();

        if (model.isGameOver()) {
            endGame();
        }
    }

    private void endGame() {
        gameEnded = true;
        stopTimers();

        gameView.showGameOver(model.getScore(), model.isWon());
    }

    private void stopTimers() {
        // TODO: stop both timers
    }
}
