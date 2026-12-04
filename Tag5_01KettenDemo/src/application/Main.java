package application;

import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        Optional<String> op;
        if(getString() == null)
            op = Optional.empty();
        else
            op =Optional.of(getString());

    }

    private static String getString() {
        return null;
    }

}
