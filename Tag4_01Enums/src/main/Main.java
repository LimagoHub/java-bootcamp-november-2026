package main;

import kalender.Monat;

public class Main {

    public static void main(String[] args) {

        // 1. Einen einzelnen Wert benutzen: Typname.WERT
        Monat monat = Monat.FEBRUAR;
        System.out.println(monat);                    // toString() liefert den Namen: FEBRUAR
        System.out.println(monat.getTage());          // 28
        System.out.println(monat.getNummer());        // 2
        System.out.println(monat.naechster());        // MAERZ
        System.out.println(Monat.DEZEMBER.naechster()); // JANUAR

        System.out.println("--------------------------");

        // 2. Alle Werte durchlaufen: values() liefert ein Array -> for-each-Schleife
        int summe = 0;
        for (Monat m : Monat.values()) {
            System.out.printf("%2d. %-10s %d Tage, Quartal %d%n",
                    m.getNummer(), m, m.getTage(), m.getQuartal());
            summe += m.getTage();
        }
        System.out.println("Tage im Jahr: " + summe); // 365

        System.out.println("--------------------------");

        // 3. Vom Text zum enum-Wert: valueOf
        Monat aus = Monat.valueOf("MAI");
        System.out.println(aus + " hat " + aus.getTage() + " Tage");

        // Achtung: Gibt es den Namen nicht (Groß-/Kleinschreibung zählt!),
        // wirft valueOf eine IllegalArgumentException.
        try {
            Monat.valueOf("Mai");
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler: " + e.getMessage());
        }

        System.out.println("--------------------------");

        // 4. Vergleichen: Jeder Wert existiert genau einmal -> == ist sicher
        if (monat == Monat.FEBRUAR) {
            System.out.println("Es ist Februar.");
        }
        // compareTo vergleicht die Position in der Liste (negativ = liegt davor)
        System.out.println(Monat.MAERZ.compareTo(Monat.JUNI)); // -3

        System.out.println("--------------------------");

        // 5. switch über ein enum: im case steht nur der Name, ohne "Monat."
        for (Monat m : Monat.values()) {
            System.out.println(m + ": " + jahreszeit(m));
        }
    }

    // switch-Ausdruck mit Pfeilsyntax. Mehrere Werte durch Komma getrennt.
    // Weil alle zwölf Monate abgedeckt sind, braucht es kein default -
    // der Compiler prüft das bei enums nach.
    private static String jahreszeit(final Monat m) {
        return switch (m) {
            case DEZEMBER, JANUAR, FEBRUAR -> "Winter";
            case MAERZ, APRIL, MAI -> "Frühling";
            case JUNI, JULI, AUGUST -> "Sommer";
            case SEPTEMBER, OKTOBER, NOVEMBER -> "Herbst";
        };
    }
}
