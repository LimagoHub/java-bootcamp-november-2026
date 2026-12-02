package gui;

import java.awt.*;

public class Fenster extends Frame {

    private static final int SIZE = 500;
    private int x, y;

    public Fenster(){
        x = y = SIZE / 2;
        setSize(SIZE, SIZE);
        setVisible(true);
    }

    @Override
    public void paint(final Graphics g) {
        g.drawRect(x,y,50,50);
    }

    public static void main(String[] args) {
        new Fenster();
    }
}
