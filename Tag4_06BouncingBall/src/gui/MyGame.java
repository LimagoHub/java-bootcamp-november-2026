package gui;

import items.Ball;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class MyGame extends Frame {

    private final int SIZE = 800;
    private static final int PAUSE_MS = 16;   // ca. 60 Bilder pro Sekunde
    private boolean gameover = false;
    private final Ball ball;

    public MyGame() {
        setSize(SIZE,SIZE);
        ball = new Ball(SIZE / 2, SIZE / 2, 20, Color.RED, 3, 5);
        setResizable(false);
        // Ohne Listener laesst sich das Fenster nicht schliessen.
        // System.exit beendet auch die Gameloop, die im main-Thread laeuft.
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(final WindowEvent e) {
                System.exit(0);
            }
        });
        setVisible(true);
        createBufferStrategy(2);
    }

    private void gameloop(){
        while(! gameover) {
            calculateScene();
            renderScene();
            pause();
        }
        System.out.println("und Tschuess ....");
    }
    private void calculateScene() {
        ball.bewegen();
        // Die Position ist von aussen abfragbar.
        // getInsets(): Rand und Titelleiste des Fensters liegen INNERHALB von 0..SIZE,
        // die nutzbare Flaeche ist also kleiner.
        Insets rand = getInsets();
        if(ball.getX() <= rand.left || ball.getX() + ball.getBreite() >= SIZE - rand.right)
            ball.xRichtungUmkehren();
        if(ball.getY() <= rand.top )
            ball.yRichtungUmkehren();

        if(ball.getY() > SIZE) {
            gameover = true;
        }
    }
    // Ohne Pause liefe die Schleife so schnell, wie der Rechner kann:
    // Das Spieltempo haengt dann vom Rechner ab und eine CPU laeuft auf Volllast.
    private void pause() {
        try {
            Thread.sleep(PAUSE_MS);
        } catch (InterruptedException e) {
            gameover = true;
        }
    }

    private void renderScene() {
        Graphics g = null;
        try {
            g = getBufferStrategy().getDrawGraphics();
            g.clearRect(0, 0, getWidth(), getHeight());
            ball.draw(g);   // der Ball zeichnet sich selbst
            if(gameover){
                g.setColor(Color.BLACK);
                g.drawString("Game over", 100,100);
            }
        } finally {
            if (g != null) {
                g.dispose();
            }

        }
        getBufferStrategy().show();
    }

    public static void main(String[] args) {
        new MyGame().gameloop();
    }
}
