package gui;

import java.awt.*;
import java.awt.event.*;

public class Fenster extends Frame  {

    public Fenster() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(final KeyEvent e) {
                beenden();
            }
        });
        addWindowListener(new MyWindowListener());
        setSize(300,300);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Fenster();
    }

    private void beenden() {
        dispose();
    }
    /*private class MyKeyListener extends KeyAdapter {

        @Override
        public void keyPressed(final KeyEvent e) {
            beenden();
        }

    }*/

    private class MyWindowListener extends WindowAdapter {
        @Override
        public void windowClosing(final WindowEvent e) {
            beenden();
        }
    }
}
