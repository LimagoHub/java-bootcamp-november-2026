package kalender;

public enum Monat {
    JANUAR(31),
    FEBRUAR(28),
    MAERZ(31);

    private final int tage;

    Monat(final int tage){
        this.tage = tage;
    }

    public int getTage() {
        return tage;
    }
}
