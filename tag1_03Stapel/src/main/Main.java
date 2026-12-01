package main;

import container.Stapel;
import container.StapelException;
import geometrie.Kreis;
import geometrie.Punkt;
import tiere.Schwein;

public class Main {

    public static void main(String[] args) {
        try {
            foo();
        } catch (StapelException e) {
            e.printStackTrace();
        }
    }

    private static void foo() throws StapelException {
        Stapel<Punkt> stapel = new Stapel<>(-10);

        for(int i = 0; i < 10; i++){
            //if(! stapel.isFull()) {
                //stapel.push(i);
                //stapel.push(new Schwein("Schwein Nr." + i));
                stapel.push(new Punkt(i,i));
                stapel.push(new Kreis(i,i));
           // }
        }

        while(! stapel.isEmpty()){

                System.out.println(stapel.pop());

        }
    }
}
