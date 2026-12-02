package model;

import java.awt.*;

public class Ufo {
    private double x;
    private double y;
    private final double velocityX;
    private final double velocityY;
    private Color color;

    public Ufo() {
        x = Math.random() * 2000;
        y = Math.random() * 2000;
        velocityX = Math.random() * 4 - 2;
        velocityY = Math.random() * 4 - 2;
        updateColor();
    }

    public void step(int width, int height) {
        x += velocityX;
        if (x > width) {
            x = 0;
        }
        if (x < 0) {
            x = width;
        }
        y += velocityY;
        if (y > height) {
            y = 0;
        }
        if (y < 0) {
            y = height;
        }
    }

    public void moveTo(double x, double y) {
        this.x = x;
        this.y = y;
    }

    void updateColor() {
        this.color = new Color((float) Math.random(), (float) Math.random(), (float) Math.random());
    }

    public double getY() {
        return this.y;
    }

    public double getX() {
        return this.x;
    }

    public Color getColor() {
        return this.color;
    }
}
