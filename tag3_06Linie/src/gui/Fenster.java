package gui;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

public class Fenster extends Frame  {

    private static final int SIZE = 1000;


    private BufferedImage image = new BufferedImage(SIZE,SIZE,BufferedImage.TYPE_INT_RGB);

    public Fenster() {
        addMouseListener(new MyMouseListener());
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(final WindowEvent e) {
               dispose();
            }
        });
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



    private class MyMouseListener extends MouseAdapter {

        private int x,y;
        
        @Override
        public void mousePressed(final MouseEvent e) {
            x = e.getX();
            y = e.getY();
        }

        @Override
        public void mouseReleased(final MouseEvent e) {
            Graphics schattenfenster = null;
            try {
                schattenfenster = image.getGraphics();
                schattenfenster.drawLine(x,y, e.getX(),e.getY());
            } finally {
                if (schattenfenster != null) schattenfenster.dispose();
            }
            repaint();
        }

    }



}
