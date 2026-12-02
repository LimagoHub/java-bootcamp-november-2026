package gui;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import static java.awt.event.KeyEvent.*;

public class Fenster extends Frame implements KeyListener {

    private static final int SIZE = 500;

    private int x, y;

    private String message = "Hallo";


    public Fenster()  {
        x = y = SIZE/2;
        addKeyListener(this);
        setSize(SIZE,SIZE);
        setVisible(true);
    }

    @Override
    public void paint(final Graphics g) {
        g.drawString(message, 100,100);
        g.drawRect(x,y, 20,20);
    }

    public static void main(String[] args) {
        new Fenster();
    }

    @Override
    public void keyTyped(final KeyEvent e) {

    }

    @Override
    public void keyPressed(final KeyEvent e) {

        switch (e.getKeyCode()){
            case VK_ESCAPE-> dispose();
            case VK_RIGHT -> x++;
            case VK_LEFT -> x --;
            case VK_DOWN -> y++;
            case VK_UP -> y--;
        }
        message = "Taste wurde gedrueckt";
        repaint();
    }

    @Override
    public void keyReleased(final KeyEvent e) {

    }
}
