package pacman.controller;

import pacman.model.Direction;
import pacman.model.PacmanModel;
import pacman.persistence.ScoreEntry;
import pacman.persistence.ScoreRepository;
import pacman.view.GameView;

import javax.swing.Timer;

public class GameController {
    private static final int PACMAN_DELAY = 140;
    private static final int GHOST_DELAY = 350;

    private final PacmanModel model;
    private final GameView gameView;
    private final ScoreRepository scoreRepository;
    private final Timer pacmanTimer;
    private final Timer ghostTimer;
    private boolean gameEnded = false;

    public GameController(PacmanModel model, GameView gameView, ScoreRepository scoreRepository) {
        this.model = model;
        this.gameView = gameView;
        this.scoreRepository = scoreRepository;

        pacmanTimer = new Timer(PACMAN_DELAY, e -> tick(model::stepPacman));
        ghostTimer = new Timer(GHOST_DELAY, e -> tick(model::stepGhosts));

        gameView.addScoreboardListener(e -> openScoreboard());
        setupControls();

        pacmanTimer.start();
        ghostTimer.start();
    }

    private void setupControls() {
        Direction.MOVES
                .forEach(direction -> gameView.bindKey(direction.name(), () -> model.requestDirection(direction)));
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
        boolean wasRunning = pacmanTimer.isRunning();
        stopTimers();

        gameView.showScoreboard(scoreRepository.findTopScores());

        if (wasRunning && !gameEnded) {
            pacmanTimer.start();
            ghostTimer.start();
        }
    }

    private void stopTimers() {
        pacmanTimer.stop();
        ghostTimer.stop();
    }
}
