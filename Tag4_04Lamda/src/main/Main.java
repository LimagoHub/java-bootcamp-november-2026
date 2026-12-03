package main;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {

        System.out.println(myFunc().get());
    }

    private Supplier<Integer > myFunc() {

        int x = 10;
        Supplier<Integer > retval = ()->42+x;

        return retval;
    }

    private void peter(String message) {

    }
}


