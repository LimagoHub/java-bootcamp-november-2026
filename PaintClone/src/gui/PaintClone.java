package gui;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;

import static gui.PaintClone.Form.*;

public class PaintClone extends Frame {

    private static final int SIZE = 1200;

    public enum Form {LINIE, RECHTECK, OVAL,LOESCHEN;}

    private final BufferedImage image = new BufferedImage(SIZE,SIZE, BufferedImage.TYPE_INT_RGB);
    private Form form = LINIE;
    private Color farbe = Color.WHITE;

    public PaintClone() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(final WindowEvent e) {
                dispose();
            }
        });
        addMouseListener(new MyMouseListener());
        setSize(SIZE, SIZE);
        setResizable(false);
        setBackground(Color.BLACK);
        setMenuBar(new MyMenuBar(this));
    }

    public static void main(String[] args) {
        new PaintClone().setVisible(true);
    }

    @Override
    public void paint(final Graphics g) {
        g.drawImage(image,0,0, this);
    }

    public Form getForm() {
        return form;
    }

    public void setForm(final Form form) {
        this.form = form;
    }

    public Color getFarbe() {
        return farbe;
    }

    public void setFarbe(final Color farbe) {
        this.farbe = farbe;
    }

    private void drawShape(Rectangle r){
        Graphics backbuffer = null;
        try {
            backbuffer = image.getGraphics();
            backbuffer.setColor(getFarbe());
            // r.x/r.y = Startpunkt, r.width/r.height = Endpunkt (nicht Breite/Höhe!)
            int links = Math.min(r.x, r.width);
            int oben = Math.min(r.y, r.height);
            int breite = Math.abs(r.width - r.x);
            int hoehe = Math.abs(r.height - r.y);
            switch (getForm()) {
                case LINIE -> backbuffer.drawLine(r.x, r.y, r.width, r.height);
                case RECHTECK -> backbuffer.drawRect(links, oben, breite, hoehe);
                case OVAL -> backbuffer.drawOval(links, oben, breite, hoehe);
                case LOESCHEN -> backbuffer.clearRect(links, oben, breite, hoehe);
            }
        } finally {
            if (backbuffer != null) {
                backbuffer.dispose();
            }
        }
        repaint();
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
            drawShape(new Rectangle(x,y,e.getX(), e.getY()));
        }
    }
}
