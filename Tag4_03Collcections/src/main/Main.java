package main;

import tiere.Schwein;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Set<Schwein> pigs = new HashSet<>();

        pigs.add(new Schwein("Babe", 12));
        pigs.add(new Schwein("Piggy", 10));
        pigs.add(new Schwein("Piggy", 10));
        pigs.add(new Schwein("Rudi", 9));

        pigs.forEach(System.out::println);
        pigs.forEach(s-> System.out.println(s));
        pigs.forEach(s-> s.fuettern());
        pigs.forEach(System.out::println);



    }
}
