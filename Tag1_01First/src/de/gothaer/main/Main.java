package de.gothaer.main;

import com.sun.source.tree.Tree;
import de.gothaer.tiere.Schwein;

import java.util.Comparator;
import java.util.TreeSet;


public class Main {

    public static void main(String[] args) {


       new Main().run();

    }

    private void run() {

        TreeSet<Integer> treeset = new TreeSet<>();
        treeset.add(4);
        treeset.add(5);
        treeset.add(3);
        treeset.add(5);

        treeset.forEach(System.out::println);

        TreeSet<String> strings = new TreeSet<String>();
        strings.add("drei");
        strings.add("sieben");
        strings.add("zwei");
        strings.add("acht");

        strings.forEach(System.out::println);

        Comparator<Schwein> comparator = Comparator.comparing(Schwein::getName);
        comparator = comparator.thenComparing(Comparator.naturalOrder());

        TreeSet<Schwein> schweine = new TreeSet<>(comparator);
        schweine.add(new Schwein("Piggy", 10));
        schweine.add(new Schwein("Piggy", 10));
        schweine.add(new Schwein("Babe", 12));

        schweine.forEach(System.out::println);

    }
}
