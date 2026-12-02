package kalender;

// Ein enum ist eine Klasse mit einer FESTEN Menge von Objekten.
// Es gibt genau diese zwölf Monate - mit "new Monat(...)" kann niemand weitere erzeugen.
public enum Monat {

    // Jeder Wert ruft den Konstruktor auf: JANUAR(31) entspricht "new Monat(31)".
    // Die Liste der Werte muss ganz oben stehen und endet mit einem Semikolon.
    JANUAR(31),
    FEBRUAR(28),   // fest vorgegeben, Schaltjahre werden bewusst nicht berücksichtigt
    MAERZ(31),
    APRIL(30),
    MAI(31),
    JUNI(30),
    JULI(31),
    AUGUST(31),
    SEPTEMBER(30),
    OKTOBER(31),
    NOVEMBER(30),
    DEZEMBER(31);

    // Eigenschaft (Attribut) jedes Monats.
    // final: Die Anzahl der Tage wird einmal im Konstruktor gesetzt und ändert sich nie.
    private final int tage;

    // Der Konstruktor eines enums ist immer private (auch ohne das Schlüsselwort).
    // Er wird nur von den Werten oben aufgerufen - genau einmal pro Monat.
    Monat(final int tage) {
        this.tage = tage;
    }

    // Getter - es gibt keinen Setter, die Tage sind unveränderlich.
    public int getTage() {
        return tage;
    }

    // Ein enum darf ganz normale Methoden haben.
    // ordinal() liefert die Position in der Liste: JANUAR = 0, FEBRUAR = 1, ... DEZEMBER = 11.
    public int getNummer() {
        return ordinal() + 1;
    }

    // Liefert den Folgemonat. Nach DEZEMBER kommt wieder JANUAR.
    // values() liefert ein Array mit allen Werten in der Reihenfolge der Deklaration.
    // % 12 (Rest der Division) sorgt dafür, dass aus 12 wieder 0 wird.
    public Monat naechster() {
        Monat[] alle = values();
        return alle[(ordinal() + 1) % alle.length];
    }

    // Quartal 1 bis 4: Januar-März = 1, April-Juni = 2, ...
    public int getQuartal() {
        return ordinal() / 3 + 1;   // ganzzahlige Division schneidet die Nachkommastellen ab
    }
}
