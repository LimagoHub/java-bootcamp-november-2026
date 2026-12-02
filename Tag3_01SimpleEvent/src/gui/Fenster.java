package gui;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Fenster extends Frame implements KeyListener {

    private String message = "Hallo";

    public Fenster(){
        addKeyListener(this);
        setSize(300,300);
        setVisible(true);
    }

    @Override
    public void paint(final Graphics g) {
        g.drawString(message, 50,50);
    }

    public static void main(String[] args) {
        new Fenster();
    }

    @Override
    public void keyTyped(final KeyEvent e) {

    }

    @Override
    public void keyPressed(final KeyEvent e) {
        message = "Taste wurde gedrueckt";
        repaint();
    }

    @Override
    public void keyReleased(final KeyEvent e) {

    }
}
