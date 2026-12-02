package pacman.controller;

import pacman.model.PacmanModel;
import pacman.persistence.ScoreEntry;
import pacman.persistence.ScoreRepository;
import pacman.view.GameView;

public class GameController {
    private static final int PACMAN_DELAY = 140;
    private static final int GHOST_DELAY = 350;

    private final PacmanModel model;
    private final GameView gameView;
    private final ScoreRepository scoreRepository;
    // TODO: a timer for Pacman and one for the ghosts
    private boolean gameEnded = false;

    public GameController(PacmanModel model, GameView gameView, ScoreRepository scoreRepository) {
        this.model = model;
        this.gameView = gameView;
        this.scoreRepository = scoreRepository;

        // TODO: create the timers: every PACMAN_DELAY ms tick(model::stepPacman),
        //       every GHOST_DELAY ms tick(model::stepGhosts)

        gameView.addScoreboardListener(e -> openScoreboard());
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

        String playerName = gameView.askPlayerName();
        if (playerName != null && !playerName.isBlank()) {
            scoreRepository.save(new ScoreEntry(playerName.trim(), model.getScore()));
        }

        gameView.showGameOver(model.getScore(), model.isWon());
        openScoreboard();
    }

    private void openScoreboard() {
        // TODO: remember whether the game was running before pausing it
        stopTimers();

        gameView.showScoreboard(scoreRepository.findTopScores());

        // TODO: if it was running and the game has not ended, restart the timers
    }

    private void stopTimers() {
        // TODO: stop both timers
    }
}
