package gui;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;


public class PaintClone extends Frame {

    private static final int SIZE = 1200;

    public PaintClone() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(final WindowEvent e) {
                dispose();
            }
        });
        setSize(SIZE, SIZE);
        setResizable(false);
        setBackground(Color.BLACK);
        setMenuBar(new MyMenuBar());
    }

    public static void main(String[] args) {
        new PaintClone().setVisible(true);
    }
}
