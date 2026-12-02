package gui;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

public class Fenster extends Frame implements MouseMotionListener {

    private static final int SIZE = 1000;
    private int x, y;

    public Fenster(){
        x = y = SIZE / 2;
        addMouseMotionListener(this);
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

    @Override
    public void mouseDragged(final MouseEvent e) {

    }

    @Override
    public void mouseMoved(final MouseEvent e) {
        x += (e.getX() - x) / 20;
        y += (e.getY() - y) / 20;
        repaint();
    }
}
