package gui;

import java.awt.*;

public class Fenster extends Frame {

    private int  counter = 0;

    public Fenster() {
        super("Ein schoenes Fenster");
        setSize(300, 300);
        setVisible(true);
    }

    @Override
    public void paint(final Graphics g) {
        g.drawString("Hallo Fenster " + counter ++, 100,100);
        g.drawLine(20,20,200,200);
        //g.setColor(Color.GREEN);
        g.setColor(new Color(255, 200,200));
        g.fillRect(20,30, 50,50);
    }

    public static void main(String[] args) {
        new Fenster();
    }
}
