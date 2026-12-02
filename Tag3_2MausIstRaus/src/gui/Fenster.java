package gui;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class Fenster extends Frame implements MouseListener {

    private String message = "Hallo";

    public Fenster() {
        addMouseListener(this);
        setSize(300,300);
        setVisible(true);
    }

    @Override
    public void paint(final Graphics g) {
        g.drawString(message, 100,100);
    }

    public static void main(String[] args) {
        new Fenster();
    }

    @Override
    public void mouseClicked(final MouseEvent e) {

    }

    @Override
    public void mousePressed(final MouseEvent e) {

    }

    @Override
    public void mouseReleased(final MouseEvent e) {

    }

    @Override
    public void mouseEntered(final MouseEvent e) {
        message ="Maus ist zuhaus";
        repaint();
    }

    @Override
    public void mouseExited(final MouseEvent e) {
        message ="Maus ist raus";
        repaint();
    }
}
