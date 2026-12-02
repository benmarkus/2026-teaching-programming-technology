package view;

import model.Ufo;
import model.UfoModel;

import javax.swing.*;
import java.awt.*;

public class DrawArea extends JPanel {
    private UfoModel model;

    public DrawArea(UfoModel model) {
        this.model = model;
    }

    @Override
    protected void paintComponent(Graphics g) {
        setBackground(model.getBackgroundColor());
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        for (Ufo ufo : model.getUfos()) {
            drawUfo(g2d, ufo);
        }
    }

    private void drawUfo(Graphics2D g2, Ufo ufo) {
        int x = (int) ufo.getX();
        int y = (int) ufo.getY();
        g2.setColor(ufo.getColor());
        g2.fillOval(x + 75, y - 25, 50, 50);
        g2.setColor(ufo.getColor().darker());
        g2.fillOval(x, y, 200, 30);
    }
}
