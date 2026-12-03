package items;

import java.awt.*;

public class Ball extends Item {

    private final Color farbe;
    private int xRichtung;
    private int yRichtung;

    public Ball(int x, int y, int durchmesser, Color farbe, int xRichtung, int yRichtung) {
        super(x, y, durchmesser, durchmesser);
        this.farbe = farbe;
        this.xRichtung = xRichtung;
        this.yRichtung = yRichtung;
    }

    public void bewegen() {
        bounds.translate(xRichtung, yRichtung);
    }

    public void xRichtungUmkehren() {
        xRichtung = -xRichtung;
    }

    public void yRichtungUmkehren() {
        yRichtung = -yRichtung;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(farbe);
        g.fillOval(bounds.x, bounds.y, bounds.width, bounds.height);
    }
}
