package gui;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;

public class Fenster extends Frame implements MouseListener {

    private static final int SIZE = 1000;
    private int x1,y1,x2,y2;

    private BufferedImage image = new BufferedImage(SIZE,SIZE,BufferedImage.TYPE_INT_RGB);

    public Fenster() {
        addMouseListener(this);
        x1 = x2 = y1 = y2 = -1;
        setSize(SIZE,SIZE);
        setResizable(false);
        setBackground(Color.BLACK);
        setVisible(true);
    }


    @Override
    public void paint(final Graphics g) {
       g.drawImage(image, 0,0, this);
    }

    public static void main(String[] args) {
        new Fenster();
    }

    @Override
    public void mouseClicked(final MouseEvent e) {

    }

    @Override
    public void mousePressed(final MouseEvent e) {
        x1 = e.getX();
        y1 = e.getY();
    }

    @Override
    public void mouseReleased(final MouseEvent e) {
        Graphics schattenfenster = null;
        try {
            schattenfenster = image.getGraphics();
            schattenfenster.drawLine(x1,y1, e.getX(),e.getY());
        } finally {
            if (schattenfenster != null) schattenfenster.dispose();
        }
        repaint();
    }

    @Override
    public void mouseEntered(final MouseEvent e) {

    }

    @Override
    public void mouseExited(final MouseEvent e) {

    }
}
