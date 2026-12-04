package main;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {
       new Main().run();
    }

    private void run() {
        var list = List.of("Eins","zwei", "drei","vier", "Hallo Welt");

        list.stream().peek(System.out::println).toList();//.forEach(System.out::println);

    }

    private boolean isPrime(int possiblePrime ) {
        if (possiblePrime < 2) return false;   // 0, 1 und negative Zahlen sind keine Primzahlen
        for(int i = 2; i<=possiblePrime/2 ; i++) {
            if(possiblePrime % i == 0) return false;
        }
        return true;
    }
}
