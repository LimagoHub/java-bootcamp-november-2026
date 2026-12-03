package tiere;

import java.util.Objects;

public class Schwein implements Comparable<Schwein>{

    // Instanzvariablen, Eigenschaften, Attribute
    private String name;
    private int gewicht;

    private static int counter;


    //Klassenkonstruktor
    static {
        Schwein.counter = 0;
    }

    //Instanzkonstruktor
    public Schwein() {
        this("Nobody");
    }
    public Schwein(String name) {
        this.name = name;
        this.gewicht = 10;
        Schwein.counter++;
    }

    public Schwein(String name, int gewicht) {
        this.name = name;
        this.gewicht = gewicht;
        Schwein.counter++;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Quuiek");
        counter--;
    }

    public static int getCounter() {
        return counter;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public int getGewicht() {
        return gewicht;
    }

    private void setGewicht(final int gewicht) {

        this.gewicht = gewicht;
    }

    public void fuettern() {
        setGewicht(getGewicht() + 1);
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Schwein{");
        sb.append("name='").append(name).append('\'');
        sb.append(", gewicht=").append(gewicht);
        sb.append('}');
        return sb.toString();
    }


    @Override
    public int compareTo(final Schwein other) {
        return Integer.compare(gewicht, other.gewicht);
    }

    @Override
    public boolean equals(final Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        final Schwein schwein = (Schwein) o;
        return gewicht == schwein.gewicht && Objects.equals(name, schwein.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, gewicht);
    }
}
