package items;

import java.awt.*;

/**
 * Basisklasse fuer alle Spielobjekte.
 * Jedes Item hat ein Rechteck (Position + Groesse), mit dem spaeter
 * Kollisionen erkannt werden koennen.
 */
public abstract class Item {

    protected final Rectangle bounds;

    public Item(int x, int y, int breite, int hoehe) {
        bounds = new Rectangle(x, y, breite, hoehe);
    }

    // Jedes Item weiss selbst, wie es sich zeichnet
    public abstract void draw(Graphics g);

    public int getX() {
        return bounds.x;
    }

    public int getY() {
        return bounds.y;
    }

    public int getBreite() {
        return bounds.width;
    }

    public int getHoehe() {
        return bounds.height;
    }

    public void setPosition(int x, int y) {
        bounds.setLocation(x, y);
    }

    // Fuer spaeter: Kollision mit einem anderen Item
    public boolean beruehrt(Item other) {
        return bounds.intersects(other.bounds);
    }
}
