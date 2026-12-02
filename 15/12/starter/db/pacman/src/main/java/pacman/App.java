package pacman;

import pacman.controller.GameController;
import pacman.model.PacmanModel;
import pacman.persistence.ScoreRepository;
import pacman.view.GamePanel;
import pacman.view.GameView;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PacmanModel model = new PacmanModel();
            GamePanel gamePanel = new GamePanel(model);
            GameView gameView = new GameView(gamePanel);
            new GameController(model, gameView, new ScoreRepository());
        });
    }
}
