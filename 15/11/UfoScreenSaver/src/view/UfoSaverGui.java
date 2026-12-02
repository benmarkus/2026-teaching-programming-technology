package view;

import model.UfoModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.MouseMotionListener;

public class UfoSaverGui {
    private DrawArea drawArea;
    private UfoModel model;

    public UfoSaverGui() {
        this.model = new UfoModel(0);
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel buttonPanel = new JPanel();
        Integer[] options = new Integer[]{-100, -10, -1, 1, 10, 100};
        for (Integer option : options) {
            JButton button = new JButton(option.toString());
            button.addActionListener(e -> {
                this.model.changeUfoCount(option);
            });
            buttonPanel.add(button);
        }

        JButton changeBackgroundButton = new JButton("Change Background");
        changeBackgroundButton.addActionListener(e -> {
            model.setRandomBackgroundColor();
        });
        buttonPanel.add(changeBackgroundButton);
        frame.getContentPane().add(BorderLayout.SOUTH, buttonPanel);

        this.drawArea = new DrawArea(this.model);
        drawArea.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                model.moveAllTo(e.getX(), e.getY());
            }
        });
        frame.getContentPane().add(BorderLayout.CENTER, drawArea);

        Timer timer = new Timer(1000, e -> {
            this.model.step(frame.getWidth(), frame.getHeight());
            drawArea.repaint();
        });
        timer.start();

        frame.setVisible(true);
        frame.pack();
    }
}
