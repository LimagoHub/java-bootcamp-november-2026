package gui;

import items.Ball;

import java.awt.*;

public class MyGame extends Frame {

    private final int SIZE = 800;
    private boolean gameover = false;
    private final Ball ball;

    public MyGame() {
        setSize(SIZE,SIZE);
        ball = new Ball(SIZE / 2, SIZE / 2, 20, Color.RED, 3, 5);
        setResizable(false);
        setVisible(true);
        createBufferStrategy(2);
    }

    private void gameloop(){
        while(! gameover) {
            calculateScene();
            renderScender();
        }
        System.out.println("und Tschuess ....");
    }
    private void calculateScene() {
        ball.bewegen();
        // Die Position ist von aussen abfragbar
        if(ball.getX() <= 0 || ball.getX() + ball.getBreite() >= SIZE)
            ball.xRichtungUmkehren();
        if(ball.getY() <= 0 )
            ball.yRichtungUmkehren();

        if(ball.getY() > SIZE) {
            gameover = true;
        }
    }
    private void renderScender() {
        Graphics g = null;
        try {
            g = getBufferStrategy().getDrawGraphics();
            g.clearRect(0, 0, getWidth(), getHeight());
            ball.draw(g);   // der Ball zeichnet sich selbst
            if(gameover){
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
