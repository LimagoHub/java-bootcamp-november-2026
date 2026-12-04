package client;

import collection.Liste;
import collection.ListeImpl;
import de.gothaer.tiere.Schwein;

import java.util.Scanner;

public class ListenClient {

    private final Scanner scanner = new Scanner(System.in);
    private final Liste liste = new ListeImpl();

    public void run() {
        int auswahl;
        do {
            auswahl = showMenu();
            switch (auswahl) {
                case 0 -> System.out.println("Programm beendet");
                case 1 -> liste.append(createSchwein());
                case 2 -> liste.get().ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Kein Schwein vorhanden"));
                case 3 -> meldeFehler(liste.update(createSchwein()), "Ändern nicht möglich (Liste leer)");
                case 4 -> meldeFehler(liste.remove(), "Löschen nicht möglich (Liste leer)");
                case 5 -> meldeFehler(liste.moveFirst(), "Kein erstes Element");
                case 6 -> meldeFehler(liste.moveLast(), "Kein letztes Element");
                case 7 -> meldeFehler(liste.movePrevious(), "Kein Vorgänger vorhanden");
                case 8 -> meldeFehler(liste.moveNext(), "Kein Nachfolger vorhanden");
                case 9 -> System.out.printf("empty = %s, bol = %s, eol = %s%n",
                        liste.isEmpty(), liste.isBol(), liste.isEol());
                default -> System.out.println("Ungültige Auswahl");
            }
        } while (auswahl != 0);
    }

    private int showMenu() {
        System.out.println("""
                
                0........Ende
                1........Neu
                2........Anzeigen
                3........Ändern
                4........Löschen
                5........zum Ersten
                6........zum Letzten
                7........zum Vorgänger
                8........zum Nachfolger
                9........Status anzeigen""");
        System.out.print("Ihre Wahl: ");
        String eingabe = scanner.nextLine().trim();
        try {
            return Integer.parseInt(eingabe);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private Schwein createSchwein() {
        System.out.print("Bitte geben Sie dem Schwein einen Namen: ");
        return new Schwein(scanner.nextLine().trim());
    }

    private void meldeFehler(boolean erfolg, String meldung) {
        if (!erfolg) {
            System.out.println(meldung);
        }
    }
}
