package pacman.view;

import javax.swing.*;
import java.awt.*;

public class GameView extends JFrame {
    private final GamePanel gamePanel;

    public GameView(GamePanel gamePanel) {
        this.gamePanel = gamePanel;

        setTitle("Pac-Man");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(Color.BLACK);
        add(gamePanel);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void bindKey(String key, Runnable action) {
        gamePanel.bindKey(key, action);
    }

    public void refresh() {
        gamePanel.repaint();
    }

    public void showGameOver(int score, boolean won) {
        String message = (won ? "Gratulálok, nyertél!" : "Game Over!") + " Pontszám: " + score;
        JOptionPane.showMessageDialog(this, message, "Játék vége", JOptionPane.INFORMATION_MESSAGE);
    }
}
