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

    // Vorschau der Form, die gerade mit gedrückter Maustaste gezogen wird.
    // null = es wird gerade nichts gezogen, also auch keine Vorschau anzeigen.
    // Die Vorschau landet NIE im Bild, sondern wird in paint() nur darübergemalt.
    private Rectangle vorschau = null;

    public PaintClone() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(final WindowEvent e) {
                dispose();
            }
        });
        // MouseAdapter implementiert sowohl MouseListener (pressed/released)
        // als auch MouseMotionListener (dragged). Deshalb kann EIN Objekt
        // für beide Ereignisarten angemeldet werden.
        MyMouseListener mouseListener = new MyMouseListener();
        addMouseListener(mouseListener);
        addMouseMotionListener(mouseListener);
        setSize(SIZE, SIZE);
        setResizable(false);
        setBackground(Color.BLACK);
        setMenuBar(new MyMenuBar(this));
    }

    public static void main(String[] args) {
        new PaintClone().setVisible(true);
    }

    // update() löscht normalerweise erst das ganze Fenster mit der Hintergrundfarbe
    // und ruft dann paint() auf. Beim Ziehen passiert das sehr oft -> das Bild flackert.
    // Da unser Bild ohnehin die ganze Fläche überdeckt, lassen wir das Löschen weg.
    @Override
    public void update(final Graphics g) {
        paint(g);
    }

    @Override
    public void paint(final Graphics g) {
        // 1. Das fertige Bild anzeigen (alles, was schon gezeichnet wurde)
        g.drawImage(image,0,0, this);
        // 2. Falls gerade gezogen wird: die Vorschau direkt auf den Bildschirm malen.
        //    Beim nächsten repaint() ist sie wieder weg, weil Schritt 1 sie übermalt.
        if (vorschau != null) {
            g.setColor(getFarbe());
            zeichneForm(g, vorschau);
        }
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

    // Zeichnet die aktuelle Form mit dem übergebenen Zeichenstift.
    // Der Stift entscheidet, WOHIN gezeichnet wird:
    //   - Stift vom Bild (backbuffer)  -> dauerhaft ins Bild
    //   - Stift aus paint() (g)        -> nur auf den Bildschirm (Vorschau)
    // So steht die Zeichenlogik nur EINMAL im Programm.
    private void zeichneForm(final Graphics g, final Rectangle r) {
        // r.x/r.y = Startpunkt, r.width/r.height = Endpunkt (nicht Breite/Höhe!)
        int links = Math.min(r.x, r.width);
        int oben = Math.min(r.y, r.height);
        int breite = Math.abs(r.width - r.x);
        int hoehe = Math.abs(r.height - r.y);
        switch (getForm()) {
            case LINIE -> g.drawLine(r.x, r.y, r.width, r.height);
            case RECHTECK -> g.drawRect(links, oben, breite, hoehe);
            case OVAL -> g.drawOval(links, oben, breite, hoehe);
            case LOESCHEN -> g.clearRect(links, oben, breite, hoehe);
        }
    }

    // Zeichnet die Form endgültig ins Bild.
    private void drawShape(Rectangle r){
        Graphics backbuffer = null;
        try {
            backbuffer = image.getGraphics();
            backbuffer.setColor(getFarbe());
            zeichneForm(backbuffer, r);
        } finally {
            if (backbuffer != null) {
                backbuffer.dispose();
            }
        }
        repaint();
    }

    private class MyMouseListener extends MouseAdapter {

        private int x,y;   // Startpunkt

        @Override
        public void mousePressed(final MouseEvent e) {
            x = e.getX();
            y = e.getY();
        }

        // Wird bei JEDER Mausbewegung mit gedrückter Taste aufgerufen.
        // Nur Zustand ändern (Vorschau merken) und neu zeichnen lassen -
        // ins Bild wird hier NICHTS gemalt.
        @Override
        public void mouseDragged(final MouseEvent e) {
            vorschau = new Rectangle(x, y, e.getX(), e.getY());
            repaint();
        }

        // Taste losgelassen: Vorschau verwerfen, Form endgültig ins Bild zeichnen.
        @Override
        public void mouseReleased(final MouseEvent e) {
            vorschau = null;
            drawShape(new Rectangle(x,y,e.getX(), e.getY()));
        }
    }
}
