package main;

import kalender.Monat;

public class Main {

    public static void main(String[] args) {
        Monat m = Monat.JANUAR;

        System.out.println(m.name());
        System.out.println(m.ordinal());

        Monat [] alle = Monat.values();
    }
}
