package pacman.view;

import pacman.model.GameMap;
import pacman.model.Ghost;
import pacman.model.Pacman;
import pacman.model.PacmanModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.stream.IntStream;

public class GamePanel extends JPanel {
    private static final int HUD_HEIGHT = 40;
    private static final Color WALL_COLOR = new Color(30, 80, 220);
    private static final Color[] GHOST_COLORS = {Color.RED, Color.PINK, Color.CYAN};

    private final PacmanModel model;

    public GamePanel(PacmanModel model) {
        this.model = model;

        GameMap gameMap = model.getGameMap();
        setPreferredSize(new Dimension(
                gameMap.getCols() * gameMap.getTileSize(),
                gameMap.getRows() * gameMap.getTileSize() + HUD_HEIGHT));
        setBackground(Color.BLACK);
    }

    public void bindKey(String key, Runnable action) {
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(key), key);
        getActionMap().put(key, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                action.run();
            }
        });
    }

    private void drawMap(Graphics g) {
        GameMap gameMap = model.getGameMap();
        int tileSize = gameMap.getTileSize();

        for (int row = 0; row < gameMap.getRows(); row++) {
            for (int col = 0; col < gameMap.getCols(); col++) {
                int x = col * tileSize;
                int y = row * tileSize + HUD_HEIGHT;

                switch (gameMap.getCell(row, col)) {
                    case WALL -> {
                        g.setColor(WALL_COLOR);
                        g.fillRect(x, y, tileSize, tileSize);
                    }
                    case COIN -> {
                        g.setColor(Color.YELLOW);
                        g.fillOval(x + tileSize / 2 - 3, y + tileSize / 2 - 3, 6, 6);
                    }
                    case EMPTY -> { }
                }
            }
        }
    }

    private void drawPacman(Graphics g) {
        Pacman pacman = model.getPacman();
        int tileSize = model.getGameMap().getTileSize();
        int x = pacman.getCol() * tileSize + 4;
        int y = pacman.getRow() * tileSize + HUD_HEIGHT + 4;
        int size = tileSize - 8;

        g.setColor(Color.YELLOW);
        if (!pacman.isMouthOpen()) {
            g.fillOval(x, y, size, size);
            return;
        }

        int startAngle = switch (pacman.getDirection()) {
            case LEFT -> 210;
            case UP -> 120;
            case DOWN -> 300;
            default -> 30;
        };
        g.fillArc(x, y, size, size, startAngle, 300);
    }

    private void drawHud(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        FontMetrics metrics = g.getFontMetrics();
        int baseline = (HUD_HEIGHT + metrics.getAscent()) / 2 - 2;

        g.drawString("SCORE: " + model.getScore(), 15, baseline);

        String lives = "LIVES: " + model.getLives();
        g.drawString(lives, getWidth() - metrics.stringWidth(lives) - 15, baseline);
    }

    private void drawGhosts(Graphics g) {
        int tileSize = model.getGameMap().getTileSize();
        List<Ghost> ghosts = model.getGhosts();
        IntStream.range(0, ghosts.size()).forEach(i -> {
            Ghost ghost = ghosts.get(i);
            int x = ghost.getCol() * tileSize + 4;
            int y = ghost.getRow() * tileSize + HUD_HEIGHT + 4;
            drawGhost(g, x, y, GHOST_COLORS[i % GHOST_COLORS.length], ghost.getAnimationFrame());
        });
    }

    private void drawGhost(Graphics g, int x, int y, Color color, boolean animationFrame) {
        int size = model.getGameMap().getTileSize() - 8;

        g.setColor(color);
        g.fillArc(x, y, size, size, 0, 180);
        g.fillRect(x, y + size / 2, size, size / 2);

        int footOffset = animationFrame ? 3 : 0;
        for (int i = 0; i < 3; i++) {
            int footX = x + i * (size / 3);
            g.fillOval(footX, y + size - 5 + footOffset, size / 3 + 2, 8);
        }

        g.setColor(Color.WHITE);
        g.fillOval(x + 5, y + 9, 7, 9);
        g.fillOval(x + 16, y + 9, 7, 9);

        g.setColor(Color.BLUE);
        g.fillOval(x + 7, y + 12, 3, 4);
        g.fillOval(x + 18, y + 12, 3, 4);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawHud(g);
        drawMap(g);
        drawGhosts(g);
        drawPacman(g);
    }
}
