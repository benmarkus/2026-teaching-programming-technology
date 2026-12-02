package model;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UfoModel {
    private List<Ufo> ufos;
    private Color backgroundColor;

    public UfoModel(int ufoCount) {
        this.ufos = new ArrayList<>();
        setRandomBackgroundColor();
        changeUfoCount(ufoCount);
    }

    public void setRandomBackgroundColor() {
        this.backgroundColor = new Color((float) Math.random(), (float) Math.random(), (float) Math.random());
    }

    public void changeUfoCount(int amount) {
        if (amount < 0) {
            int i = Math.abs(amount);
            removeUfos(i);
        } else {
            addUfos(amount);
        }
    }

    private void removeUfos(int amount) {
        for (int i = 1; i <= amount && !ufos.isEmpty(); i++) {
            this.ufos.removeLast();
        }
    }

    private void addUfos(int amount) {
        for (int i = 1; i <= amount; i++) {
            this.ufos.add(new Ufo());
        }
    }

    public List<Ufo> getUfos() {
        return Collections.unmodifiableList(ufos);
    }

    public Color getBackgroundColor() {
        return this.backgroundColor;
    }

    private final double COLOR_CHANGE_CHANCE = 3e-3;

    public void step(int width, int height) {
        for (Ufo ufo : ufos) {
            ufo.step(width, height);
            if (Math.random() < COLOR_CHANGE_CHANCE) {
                ufo.updateColor();
            }
        }
    }

    public void moveAllTo(int x, int y) {
        for (Ufo ufo : ufos) {
            ufo.moveTo(x, y);
        }
    }
}











