# Java-Bootcamp November 2026 – Skript für Anfänger

Dieses Skript erklärt systematisch alle Java-Konzepte, die in den Beispielprojekten dieses Repositories vorkommen. Jedes Kapitel enthält die Idee, ein kleines Beispiel und einen Verweis auf die Stelle im Projekt, wo du das Konzept im Original findest.

> **Word-Fassung:** Dasselbe Skript liegt als [`Skript_Java-Bootcamp.docx`](Skript_Java-Bootcamp.docx) im Repository – zum Ausdrucken und für eigene Kommentare und Notizen.

## Inhaltsverzeichnis

1. [Projektüberblick](#1-projektüberblick)
2. [Grundlagen: Programme, Klassen, Pakete](#2-grundlagen-programme-klassen-pakete)
3. [Klassen und Objekte](#3-klassen-und-objekte)
4. [Konstruktoren und `this`](#4-konstruktoren-und-this)
5. [Kapselung und Sichtbarkeit](#5-kapselung-und-sichtbarkeit)
6. [Statische Elemente (`static`) und Konstanten (`final`)](#6-statische-elemente-static-und-konstanten-final)
7. [Vererbung](#7-vererbung)
8. [Interfaces](#8-interfaces)
9. [Generics](#9-generics)
10. [Collections, Sortieren und Vergleichen](#10-collections-sortieren-und-vergleichen)
11. [Fehlerbehandlung (Exceptions)](#11-fehlerbehandlung-exceptions)
12. [Rekursion](#12-rekursion)
13. [Arrays](#13-arrays)
14. [Grafische Oberfläche mit AWT](#14-grafische-oberfläche-mit-awt)
15. [Ereignisse und Listener (Events)](#15-ereignisse-und-listener-events)
16. [`switch`, `static import` und Fenster schließen](#16-switch-static-import-und-fenster-schließen)
17. [Initialisierungsreihenfolge und Überschreiben im Konstruktor](#17-initialisierungsreihenfolge-und-überschreiben-im-konstruktor)
18. [Speicherverwaltung und `finalize`](#18-speicherverwaltung-und-finalize)
19. [Innere Klassen, anonyme Klassen und Adapter](#19-innere-klassen-anonyme-klassen-und-adapter)
20. [Zeichnen ins Bild: `BufferedImage` und Doppelpufferung](#20-zeichnen-ins-bild-bufferedimage-und-doppelpufferung)
21. [Projekt: Ein einfacher Paint-Klon](#21-projekt-ein-einfacher-paint-klon)
22. [Aufzählungstypen (`enum`) mit Eigenschaften](#22-aufzählungstypen-enum-mit-eigenschaften)
23. [Lambdas und Methodenreferenzen](#23-lambdas-und-methodenreferenzen)
24. [Streams – ein erster Einblick](#24-streams--ein-erster-einblick)
25. [Eine einfache Gameloop: `Tag4_06BouncingBall`](#25-eine-einfache-gameloop-tag4_06bouncingball)
26. [Projekt: Eine verkettete Liste (`Tag5_01KettenDemo`)](#26-projekt-eine-verkettete-liste-tag5_01kettendemo)
27. [Knifflige Stellen vertieft](#27-knifflige-stellen-vertieft)
28. [Kleine Stolpersteine in den Beispielen](#28-kleine-stolpersteine-in-den-beispielen)
29. [Glossar](#29-glossar)

---

## 1. Projektüberblick

Das Repository enthält mehrere kleine IntelliJ-IDEA-Projekte. Jedes Projekt zeigt einen Themenblock.

| Projekt | Thema | Zentrale Konzepte |
|---|---|---|
| `Tag1_01First` | Erste Klassen, Interfaces, Sortierung | Klassen, Konstruktoren, `static`, `Comparable`, `Comparator`, `TreeSet`, Interfaces mit `default`, Generics |
| `Tag1_02Geometrie` | Geometrische Figuren | Vererbung, `super`, Überladen, Überschreiben, Kapselung, `toString` |
| `tag1_03Stapel` | Datenstruktur Stapel | Generics, eigene Exceptions, `throws`, Polymorphie, Arrays |
| `Tag2Fehler` | Fehlerbehandlung | `try`/`catch`, Multi-Catch, Laufzeitfehler |
| `Tag2_01Rekursion` | Rekursion | Rekursive Methoden, Arrays kopieren |
| `Tag2_03Office` | Interfaces und Vererbung | `@FunctionalInterface`, `implements` + `extends`, Polymorphie |
| `SimpleWindow` | Fenster zeichnen | AWT, `Frame`, `paint`, Grafik-Primitive |
| `Tag3_01SimpleEvent` | Erstes Ereignis | `KeyListener`, `addKeyListener`, `repaint` |
| `Tag3_2MausIstRaus` | Mausereignisse | `MouseListener`, `mouseEntered`/`mouseExited` |
| `Tag3_04KeyUebung` | Rechteck per Pfeiltasten steuern | `switch`-Ausdruck, `static import`, `dispose`, `getKeyCode` |
| `Tag3_05RechteckJagen` | Rechteck folgt der Maus (Spiel in Arbeit) | `MouseMotionListener`, `mouseMoved`, Konstanten, sanftes Nachziehen |
| `tag3_06Linie` | Linie mit der Maus ziehen | `BufferedImage` als „Schattenfenster", `mousePressed`/`mouseReleased`, `try`/`finally` |
| `Tag3_07InnerClass` | Listener ohne `implements` am Fenster | anonyme Klasse, innere Klasse, `KeyAdapter`, `WindowAdapter` |
| `PaintClone` | Einfacher Paint-Klon (Tagesprojekt) | `enum`, `switch` über `enum`, `MenuBar`/`Menu`/`MenuItem`, `ActionListener`, innere Listener-Klassen mit Konstruktor-Parameter, `BufferedImage`, Lambda statt anonymer Klasse |
| `Tag4_01Enums` | Monate als Aufzählungstyp | `enum` mit Attribut, Konstruktor und Methoden, `values()`, `valueOf()`, `ordinal()`, `switch` über `enum` |
| `EnumDemo` | Live-Demo zum `enum` (Kurzfassung von `Tag4_01Enums`, nur drei Monate) | `enum` mit Attribut `tage`, `name()`, `ordinal()`, `values()` |
| `Tag4_02Records` | Datenklasse in einer Zeile | `record` (Konstruktor, Zugriffsmethoden, `toString`, `equals`/`hashCode` automatisch) |
| `Tag4_03Collcections` | Schweine im `HashSet` | `HashSet`, `equals`/`hashCode`, `forEach` mit Lambda und Methodenreferenz |
| `Tag4_04Lamda` | Lambdas | Lambda-Syntax, `Supplier`, eingefangene Variablen (*effektiv final*) |
| `Tag4_05Streams` | Streams (erster Einblick) | `List.of`, `var`, `stream()`, `peek`, `toList`, Faulheit (*lazy*) |
| `Tag4_06BouncingBall` | Ball prallt im Fenster ab | Gameloop, `BufferStrategy`, abstrakte Klasse `Item`, `protected`, Vererbung |
| `Tag5_01KettenDemo` | Selbst gebaute doppelt verkettete Liste mit Konsolenmenü | Referenzen, Punkt als Dereferenzierungsoperator, `null`-Wächter, private innere Klasse, `default`-Methoden, `Optional`, `Scanner`, Textblock |
| `Uebung` | Rätsel zur Initialisierung | `static`-Block, Konstruktorreihenfolge, dynamische Bindung |

Sie lassen sich einzeln in IntelliJ IDEA öffnen (Ordner jeweils als Projekt öffnen) oder per Kommandozeile kompilieren:

```bash
cd Tag2_03Office
javac -d out src/office/*.java src/main/*.java
java -cp out main.Main
```

Die Namen der Ordner folgen dem Muster `Tag<Kurstag>_<Nummer><Thema>`. Der Kurs ist abgeschlossen; das Skript bildet den Endstand ab. Tag 1–2 behandeln die Sprachgrundlagen, ab Tag 3 kommen ereignisgesteuerte Programme dazu, Tag 4 vertieft Sprachmittel wie `enum`, führt Lambdas und Streams ein und endet mit einer ersten Gameloop. Tag 5 baut eine verkettete Liste und schaut dabei genau hin, was Referenzen sind. Kapitel 27 vertieft zum Schluss die kniffligsten Stellen des Kurses.

---

## 2. Grundlagen: Programme, Klassen, Pakete

### Das kleinste Programm

Ein Java-Programm besteht aus Klassen. Gestartet wird in der Methode `main`:

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hallo Welt");
    }
}
```

- `public` – von überall aus sichtbar.
- `static` – die Methode gehört zur Klasse, es muss kein Objekt existieren (siehe Kapitel 6). Die JVM kann `main` deshalb ohne Objekt aufrufen.
- `void` – die Methode liefert keinen Rückgabewert.
- `String[] args` – Kommandozeilenargumente.
- `System.out.println(...)` – gibt Text mit Zeilenumbruch aus.

### Pakete (`package`)

Pakete gruppieren Klassen, ähnlich wie Ordner. Der Paketname steht in der ersten Zeile und muss zur Ordnerstruktur passen:

```java
package de.gothaer.tiere;   // Datei liegt in src/de/gothaer/tiere/
```

Mit `import` macht man Klassen aus anderen Paketen bekannt:

```java
import de.gothaer.tiere.Schwein;
import java.util.TreeSet;
import java.awt.*;           // alle Klassen des Pakets (Wildcard)
```

Siehe `Tag1_01First/src/de/gothaer/main/Main.java`, `Tag2_03Office/src/main/Main.java`.

### Der „Main-Trick"

In `Tag1_01First` und `Tag2_01Rekursion` steht:

```java
public static void main(String[] args) {
    new Main().run();
}
private void run() { ... }
```

Der Trick: `main` ist statisch und kann keine normalen (Instanz-)Methoden direkt aufrufen. Deshalb erzeugt man ein Objekt der eigenen Klasse und ruft darauf `run()` auf. So kann der restliche Code ohne `static` geschrieben werden.

### Kommentare

```java
// Einzeiliger Kommentar
/* Mehrzeiliger
   Kommentar */
```

---

## 3. Klassen und Objekte

Eine **Klasse** ist ein Bauplan, ein **Objekt** (Instanz) ist ein konkretes Exemplar nach diesem Bauplan.

```java
public class Schwein {
    private String name;      // Attribut / Instanzvariable
    private int gewicht;

    public void fuettern() {  // Methode
        gewicht = gewicht + 1;
    }
}
```

Objekte werden mit `new` erzeugt:

```java
Schwein s = new Schwein("Piggy");
s.fuettern();                       // Methode auf dem Objekt aufrufen
System.out.println(s.getGewicht()); // 11
```

Eine Klasse besteht aus:

| Bestandteil | Beispiel | Zweck |
|---|---|---|
| Attribute (Felder) | `private String name;` | Zustand des Objekts |
| Konstruktoren | `public Schwein(String name)` | Initialisieren eines neuen Objekts |
| Methoden | `public void fuettern()` | Verhalten |

Siehe `Tag1_01First/.../tiere/Schwein.java`, `tag1_03Stapel/.../tiere/Schwein.java`.

### Datentypen

Im Projekt kommen vor:

| Typ | Art | Beispiel |
|---|---|---|
| `int` | primitiv, ganze Zahl | `int gewicht = 10;` |
| `double` | primitiv, Kommazahl | `double radius;` |
| `boolean` | primitiv, wahr/falsch | `boolean isEmpty()` |
| `String` | Referenztyp, Text | `"Piggy"` |
| `Integer` | Wrapper-Klasse für `int` | `TreeSet<Integer>` |

Generische Typen wie `TreeSet<Integer>` können keine primitiven Typen aufnehmen – dafür gibt es die **Wrapper-Klassen** (`Integer`, `Double`, `Boolean` …). Java wandelt automatisch um (*Autoboxing*): `treeset.add(4)` wird zu `treeset.add(Integer.valueOf(4))`.

### `toString()`

Jede Klasse erbt von `Object` die Methode `toString()`. Sie wird bei `System.out.println(objekt)` automatisch aufgerufen. Wenn man sie überschreibt, erhält man lesbare Ausgaben:

```java
@Override
public String toString() {
    final StringBuilder sb = new StringBuilder("Schwein{");
    sb.append("name='").append(name).append('\'');
    sb.append(", gewicht=").append(gewicht);
    sb.append('}');
    return sb.toString();
}
// Ausgabe: Schwein{name='Piggy', gewicht=10}
```

Der **`StringBuilder`** ist die effiziente Variante, Texte aus vielen Teilen zusammenzubauen (statt vieler `+`-Verkettungen). Diese Methode wurde von der IDE generiert.

---

## 4. Konstruktoren und `this`

Ein **Konstruktor** hat den Namen der Klasse, keinen Rückgabetyp und wird bei `new` ausgeführt.

```java
public Schwein(String name) {
    this.name = name;     // this.name = Attribut, name = Parameter
    this.gewicht = 10;
}
```

### `this` als Selbstverweis

`this` bezeichnet das aktuelle Objekt. Es unterscheidet Attribut und gleichnamigen Parameter.

### Konstruktor-Überladung

Eine Klasse darf mehrere Konstruktoren mit unterschiedlichen Parameterlisten haben (*Überladen*).

### `this(...)` – Konstruktorverkettung

Ein Konstruktor kann einen anderen Konstruktor derselben Klasse aufrufen, um Code-Wiederholung zu vermeiden. Der Aufruf muss die **erste Anweisung** sein.

```java
public Schwein() {
    this("Nobody");        // ruft Schwein(String name) auf
}
```

In `Kreis` laufen alle Konstruktoren in einem zusammen:

```java
public Kreis()                              { this(0, 0, 0); }
public Kreis(double radius)                 { this(radius, 0, 0); }
public Kreis(double x, double y)            { this(0, x, y); }
public Kreis(double radius, double x, double y) {
    super(x, y);
    setRadius(radius);
}
```

> **Achtung:** `Kreis(double)` und `Kreis(double, double)` unterscheiden sich nur durch die Anzahl der Parameter. Beim Aufruf `new Kreis(i, i)` ist daher *nicht* der Radius, sondern die Position (x, y) gemeint.

### Standardkonstruktor

Definiert man keinen Konstruktor, legt Java einen parameterlosen an. Sobald man selbst einen schreibt, entfällt dieser. In `WordPad` (leere Klasse) wird deshalb der Standardkonstruktor automatisch erzeugt.

### `super(...)`

`super(x, y)` ruft den Konstruktor der Oberklasse auf (siehe Kapitel 7).

---

## 5. Kapselung und Sichtbarkeit

**Kapselung** (Information Hiding): Attribute sind `private`, der Zugriff läuft über Methoden. So kann die Klasse ungültige Zustände verhindern.

| Modifizierer | Sichtbar für |
|---|---|
| `private` | nur die eigene Klasse |
| *(ohne)* | alle Klassen im selben Paket |
| `protected` | selbes Paket und Unterklassen |
| `public` | alle |

### Getter und Setter

```java
public String getName()              { return name; }
public void   setName(String name)   { this.name = name; }
```

### Setter als Wächter

In `Punkt` begrenzen die Setter den Wertebereich auf −10 … +10:

```java
private static final double MAX = 10.0;

private void setX(double x) {
    if (x >  MAX) x =  MAX;
    if (x < -MAX) x = -MAX;
    this.x = x;
}
```

Egal von wo man `rechts(100)` aufruft – die Koordinate kann den Bereich nie verlassen. Das ist der eigentliche Nutzen der Kapselung.

### Private Setter

`Schwein.setGewicht` ist `private`. Das Gewicht kann von außen nur über `fuettern()` um 1 erhöht werden, nicht beliebig gesetzt werden. Dieses Muster nennt man *kontrollierte Zustandsänderung*.

### Konstruktor ruft Setter

`Punkt(double x, double y)` ruft `setX(x)` statt direkt `this.x = x`. Dadurch gilt die Begrenzung auch bei der Erzeugung.

---

## 6. Statische Elemente (`static`) und Konstanten (`final`)

### `static` – gehört zur Klasse, nicht zum Objekt

Ein statisches Attribut existiert genau **einmal** für die gesamte Klasse.

```java
private static int counter;           // gemeinsamer Zähler aller Schweine

public Schwein(String name) {
    ...
    Schwein.counter++;                // jedes neue Schwein zählt hoch
}

public static int getCounter() {      // statische Methode: Aufruf Schwein.getCounter()
    return counter;
}
```

Regel: Statische Methoden dürfen nur auf statische Elemente direkt zugreifen (sie haben kein `this`).

### Statischer Initialisierer („Klassenkonstruktor")

```java
static {
    Schwein.counter = 0;
}
```

Dieser Block läuft **einmal**, wenn die Klasse zum ersten Mal geladen wird – vor dem ersten Objekt. (Hier technisch überflüssig, da `int` ohnehin mit 0 startet. Er zeigt das Konzept.)

### `final`

| Verwendung | Bedeutung |
|---|---|
| `final` bei Variable/Attribut | darf nur einmal zugewiesen werden (Konstante) |
| `final` bei Parameter | darf in der Methode nicht verändert werden |
| `final` bei Klasse | keine Unterklassen möglich |
| `final` bei Methode | nicht überschreibbar |

Beispiele aus dem Projekt:

```java
private static final double MAX = 10.0;       // klassische Konstante
private static final int DEFAULT_SIZE = 10;
public void setName(final String name) { ... } // finaler Parameter
```

Konvention: Konstanten werden GROSS geschrieben.

---

## 7. Vererbung

Mit `extends` erbt eine Unterklasse alle (nicht privaten) Attribute und Methoden der Oberklasse.

```
Object
  └── Punkt          (x, y, rechts(), links(), ...)
        └── Kreis    (zusätzlich: radius)
```

```java
public class Kreis extends Punkt {
    private double radius;
    ...
}
```

Ein `Kreis` **ist ein** `Punkt` (*is-a-Beziehung*) und kann alles, was ein `Punkt` kann, z. B. `kreis.rechts()`.

### `Object` – die Wurzel

Jede Klasse erbt direkt oder indirekt von `java.lang.Object`. `class Punkt extends Object` schreibt man normalerweise nicht, es gilt automatisch. Von `Object` kommen u. a. `toString()`, `equals()`, `hashCode()`, `finalize()`.

### `super`

- `super(...)` ruft den Konstruktor der Oberklasse auf (erste Anweisung!).
- `super.methode()` ruft die Methode der Oberklasse auf.

```java
@Override
public String toString() {
    return super.toString() + ", radius=" + radius;
}
```

### Überschreiben (`@Override`)

Die Unterklasse ersetzt eine geerbte Methode durch eine eigene Version. Die Annotation `@Override` lässt den Compiler prüfen, ob die Methode wirklich existiert (schützt vor Tippfehlern).

> **Überladen ≠ Überschreiben**
> *Überladen:* gleicher Methodenname, andere Parameter (z. B. `rechts()` und `rechts(double)`).
> *Überschreiben:* gleiche Signatur in einer Unterklasse, neue Implementierung.

### Polymorphie

> **Merksatz:** *Links der Typ, rechts das Objekt.*
> Der **Typ links** bestimmt, **was ich aufrufen darf**. Das **Objekt rechts** bestimmt, **was tatsächlich passiert**.
>
> Oder kurz: **„Ein Aufruf – viele Verhaltensweisen."** Ich rufe immer dasselbe auf (`tier.sprich()`), und jedes Objekt antwortet auf seine Art.

```java
Document d = new Excel();   // links: Document (darf: drucken())  rechts: Excel (macht: Excel-Druck)
d.drucken();                // "Hier druckt Excel"
d = new Word();             // gleicher Aufruf, anderes Objekt ...
d.drucken();                // ... anderes Ergebnis
```

Merkhilfe für die Prüfung: **Kein `if (x instanceof ...)` nötig – das Objekt weiß selbst, was es tut.**

Genauer: Eine Variable vom Typ der Oberklasse kann ein Objekt der Unterklasse enthalten. Aufgerufen wird die Methode des **tatsächlichen** Objekttyps (*dynamische Bindung*):

```java
Object obj = new Kreis();
System.out.println(obj.toString());   // ruft Kreis.toString() auf
// Ausgabe: Kreis{x=0.0, y=0.0}, radius=0.0
```

Der Bezeichner `getClass().getSimpleName()` in `Punkt.toString()` liefert den Namen der tatsächlichen Klasse – daher steht dort `Kreis` und nicht `Punkt`.

Siehe `Tag1_02Geometrie/src/application/Main.java`.

### Einfachvererbung

Java erlaubt pro Klasse nur **eine** Oberklasse (`extends`), aber beliebig viele Interfaces (`implements`).

---

## 8. Interfaces

Ein **Interface** beschreibt, *was* eine Klasse können muss, aber nicht *wie*. Es ist ein Vertrag.

```java
public interface Document {
    void drucken();       // implizit public abstract
}
```

Eine Klasse erfüllt den Vertrag mit `implements`:

```java
public class Excel implements Document {
    @Override
    public void drucken() {
        System.out.println("Hier druckt Excel");
    }
}
```

### Nutzung über das Interface (Programmieren gegen Schnittstellen)

```java
Document document = new Excel();   // Variable hat Interface-Typ
document.drucken();                // "Hier druckt Excel"
```

Man kann `Excel` jederzeit durch `Word` ersetzen, ohne den restlichen Code zu ändern. Das macht Programme flexibel.

### `extends` und `implements` kombinieren

```java
public class Word extends WordPad implements Document { ... }
```

Reihenfolge: erst `extends`, dann `implements`. Siehe `Tag2_03Office`.

### `default`-Methoden

Interfaces können Methoden mit fertiger Implementierung enthalten. Implementierende Klassen erben sie, dürfen sie aber überschreiben.

```java
public interface MyListe {
    boolean moveNext();
    boolean movePrev();
    boolean empty();

    default boolean moveLast() {
        if (empty()) return false;
        while (moveNext()) { }   // läuft bis zum Ende
        return true;
    }
}
```

`moveLast()` wird allein aus den abstrakten Methoden gebaut – wer `MyListe` implementiert, bekommt `moveLast()` kostenlos.

Ähnlich in `YAC<T>`: `le` („less or equal") ist über `eq` und `lt` definiert.

### `@FunctionalInterface`

Ein Interface mit **genau einer** abstrakten Methode ist ein *funktionales Interface*. Die Annotation lässt den Compiler das prüfen. Solche Interfaces können mit Lambdas implementiert werden (siehe Kapitel 23):

```java
Document d = () -> System.out.println("Lambda druckt");
d.drucken();
```

### Abstrakte Klassen vs. Interfaces (Ausblick)

Interfaces haben keinen Zustand (Attribute) und erlauben Mehrfach-Implementierung. Eine eigene Klasse kann so mehrere Rollen übernehmen, z. B. `class Schwein implements Comparable<Schwein>, Serializable`.

---

## 9. Generics

**Generics** (Typparameter) machen Klassen typsicher und trotzdem wiederverwendbar.

```java
public class Stapel<HERBERT> {          // HERBERT ist ein Platzhalter für einen Typ
    private HERBERT[] values;

    public void push(HERBERT value) { ... }
    public HERBERT pop() { ... }
}
```

Beim Verwenden legt man den echten Typ fest:

```java
Stapel<Punkt>   punkte  = new Stapel<>();
Stapel<Schwein> schweine = new Stapel<>();
```

- Der Compiler verhindert nun, ein `Schwein` auf einen `Stapel<Punkt>` zu legen.
- Beim `pop()` ist kein Typecast nötig.
- `<>` (*Diamond-Operator*): Der Compiler leitet den Typ aus der linken Seite ab.

**Namenskonvention:** Platzhalter heißen üblicherweise `T` (Type), `E` (Element), `K`/`V` (Key/Value). Im Beispiel heißt er scherzhaft `HERBERT` – technisch ist jeder Bezeichner erlaubt. Auch `YAC<T>` ist generisch.

### Generischer Array-Cast

```java
values = (HERBERT[]) new Object[size];
```

Java erlaubt kein `new HERBERT[size]` (Typinformation wird zur Laufzeit gelöscht – *Type Erasure*). Der Umweg über `Object[]` mit Cast erzeugt eine Compiler-Warnung („unchecked cast"), ist hier aber sicher, weil das Array privat bleibt.

Siehe `tag1_03Stapel/src/container/Stapel.java`, `Tag1_01First/.../YAC.java`.

---

## 10. Collections, Sortieren und Vergleichen

### `TreeSet`

Ein `TreeSet<E>` ist eine **Menge** (keine Duplikate), die ihre Elemente **sortiert** hält.

```java
TreeSet<Integer> treeset = new TreeSet<>();
treeset.add(4);
treeset.add(5);
treeset.add(3);
treeset.add(5);               // Duplikat – wird ignoriert
treeset.forEach(System.out::println);   // 3, 4, 5
```

`forEach(System.out::println)` ist ein Vorgriff auf Kapitel 23 – gleichwertig zu `for (Integer i : treeset) { System.out.println(i); }`.

Strings sortiert er alphabetisch: `acht, drei, sieben, zwei`.

Woher weiß das `TreeSet`, was „kleiner" bedeutet? Es gibt zwei Wege:

### a) Natürliche Ordnung: `Comparable<T>`

Die Klasse selbst implementiert `compareTo`:

```java
public class Schwein implements Comparable<Schwein> {
    @Override
    public int compareTo(Schwein other) {
        return Integer.compare(gewicht, other.gewicht);
    }
}
```

Rückgabewert: negativ (ich bin kleiner), 0 (gleich), positiv (ich bin größer). `Integer` und `String` bringen das bereits mit.

### b) Externe Ordnung: `Comparator<T>`

Ein separates Objekt definiert die Reihenfolge – nützlich, wenn man die Klasse nicht ändern kann oder mehrere Ordnungen braucht.

```java
Comparator<Schwein> comparator = Comparator.comparing(Schwein::getName);
comparator = comparator.thenComparing(Comparator.naturalOrder());

TreeSet<Schwein> schweine = new TreeSet<>(comparator);
```

`Schwein::getName` ist eine *Methodenreferenz* – auch das ist ein Vorgriff auf Kapitel 23.

Das heißt: zuerst nach Name sortieren, bei gleichem Namen nach `compareTo` (also Gewicht).

### Duplikate im `TreeSet`

Ein `TreeSet` hält zwei Elemente für gleich, wenn der Vergleich `0` liefert:

```java
schweine.add(new Schwein("Piggy", 10));
schweine.add(new Schwein("Piggy", 10));   // gleicher Name + Gewicht → Duplikat
schweine.add(new Schwein("Babe", 12));
// Ausgabe: Babe, Piggy  (zwei Elemente)
```

> **Hinweis:** Eine Subtraktion (`gewicht - other.gewicht`) kann bei sehr großen Zahlen überlaufen. Deshalb nutzt `compareTo` `Integer.compare(gewicht, other.gewicht)`.

### Weitere Hinweise

- Die Variable wird oft mit dem **Interface/Obertyp** deklariert, z. B. `Set<Integer> s = new TreeSet<>();`.
- Andere Collections (nicht im Projekt): `ArrayList`, `HashSet`, `HashMap`.

Siehe `Tag1_01First/src/de/gothaer/main/Main.java`.

---

## 11. Fehlerbehandlung (Exceptions)

Zur Laufzeit können Fehler auftreten. Java meldet sie als **Exception-Objekte**.

### Die wichtigste Idee: Ablauflogik und Fehlerbehandlungslogik trennen

> **Merksatz:** *Im `try` steht, was ich **will**. Im `catch` steht, was ich tue, wenn es **nicht klappt**.*

Jedes Programm hat zwei Geschichten:

| | Ablauflogik („Happy Path") | Fehlerbehandlungslogik |
|---|---|---|
| **Frage** | Was soll passieren, wenn alles gut geht? | Was tun wir, wenn etwas schiefgeht? |
| **Wo?** | im `try`-Block bzw. im normalen Methodenrumpf | im `catch`-/`finally`-Block |
| **Beispiel** | Bild laden, Linie zeichnen, Wert vom Stapel holen | Meldung anzeigen, aufräumen, Ersatzwert nehmen |

**Früher (ohne Exceptions)** mischte man beides – nach jedem Schritt eine Prüfung des Rückgabewerts:

```java
// Ablauf und Fehlerprüfung ineinander verschränkt – schwer lesbar
int rc = oeffnen(datei);
if (rc != 0) { meldung("Fehler beim Öffnen"); return; }
rc = schreiben(datei, daten);
if (rc != 0) { schliessen(datei); meldung("Fehler beim Schreiben"); return; }
rc = schliessen(datei);
if (rc != 0) { meldung("Fehler beim Schließen"); return; }
```

**Mit Exceptions** liest sich der Ablauf am Stück, die Fehlerbehandlung steht getrennt darunter:

```java
try {
    // ---- Ablauflogik: so soll es laufen ----
    oeffnen(datei);
    schreiben(datei, daten);
    schliessen(datei);
} catch (IOException e) {
    // ---- Fehlerbehandlungslogik: nur wenn etwas schiefging ----
    meldung("Speichern fehlgeschlagen: " + e.getMessage());
}
```

Wer den Ablauf verstehen will, liest nur den `try`-Block. Wer wissen will, was bei Problemen geschieht, liest nur die `catch`-Blöcke. Genau diese **Trennung der Zuständigkeiten** ist der Hauptnutzen von Exceptions – nicht das Abfangen an sich.

Daraus folgen drei Faustregeln:

1. **Keine Ablauflogik im `catch`.** Der `catch`-Block ist kein zweiter Programmpfad für normale Fälle (also nicht „Exception als `if`-Ersatz" benutzen).
2. **Keine Fehlerprüfungen im Ablauf**, die eine Exception schon erledigt. Der Ablaufcode bleibt schlank.
3. **Fehler dort behandeln, wo man etwas Sinnvolles tun kann.** Die Methode, die einen Fehler entdeckt (`Stapel.pop`), wirft nur (`throw`); erst die Schicht, die entscheiden kann (z. B. Dialog an den Benutzer), fängt (`catch`). Dazwischen steht nur `throws`.

Eine dritte Rolle hat `finally`: Es ist **Aufräumlogik**, die immer läuft – egal ob der Ablauf gelungen ist oder nicht (siehe unten und `tag3_06Linie`).

### `try` / `catch`

```java
try {
    int[] feld = new int[2];
    feld[1000] = 100;       // Fehler! Index existiert nicht
} catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
    System.out.println(e.getMessage());
}
System.out.println("Das Programm läuft weiter.");
```

- Im `try`-Block steht der riskante Code.
- Tritt eine Exception auf, springt Java sofort zum passenden `catch`; der Rest des `try`-Blocks wird übersprungen.
- **Multi-Catch** (`A | B`): ein Block für mehrere Exception-Typen.
- Ohne `catch` bricht das Programm mit Stacktrace ab.

In `FehlerDemo` wird nur der erste Fehler behandelt: `feld[1000]` löst `ArrayIndexOutOfBoundsException` aus. Die Division `a / b` (ganzzahlig durch 0 → `ArithmeticException`) wird nie erreicht.

### Die Exception-Hierarchie

```
Throwable
├── Error                      (schwere JVM-Fehler, nicht behandeln)
└── Exception
    ├── RuntimeException       (unchecked)
    │     ├── ArithmeticException
    │     ├── ArrayIndexOutOfBoundsException
    │     ├── NegativeArraySizeException
    │     └── NullPointerException
    └── ... (checked)          z. B. IOException, StapelException
```

| Art | Eigenschaft |
|---|---|
| **Checked** (`extends Exception`) | Compiler erzwingt `try/catch` oder `throws` |
| **Unchecked** (`extends RuntimeException`) | keine Pflicht zur Behandlung, meist Programmierfehler |

### Eigene Exception

```java
public class StapelException extends Exception {
    public StapelException(String message) { super(message); }
    public StapelException(String message, Throwable cause) { super(message, cause); }
    ...
}
```

Die verschiedenen Konstruktoren spiegeln die von `Exception` wider (von der IDE generiert). `cause` ermöglicht **Exception-Verkettung**: Man verpackt die ursprüngliche Ursache in einer fachlicheren Exception.

### `throw` und `throws`

- `throw new StapelException("Underflow");` – löst eine Exception **aus**.
- `... pop() throws StapelException` – **deklariert** im Methodenkopf, dass sie auftreten kann. Aufrufer müssen sie behandeln oder selbst weiterreichen.

```java
public HERBERT pop() throws StapelException {
    if (isEmpty()) throw new StapelException("Underflow");
    return values[--index];
}
```

### Weiterreichen und Behandeln

In `tag1_03Stapel/src/main/Main.java`:

```java
public static void main(String[] args) {
    try {
        foo();
    } catch (StapelException e) {
        e.printStackTrace();       // gibt die Aufrufkette aus
    }
}

private static void foo() throws StapelException { ... }   // reicht weiter
```

Die Exception steigt die Aufrufkette hinauf (`Stapel` → `foo` → `main`), bis jemand sie fängt. Zwischen `Stapel` und `main` enthält `foo` **keinerlei Fehlerbehandlung** – nur den Ablauf und ein `throws`. Das ist die Trennung in Reinform.

### `finally` – Aufräumen, egal was passiert

```java
Graphics schattenfenster = null;
try {
    schattenfenster = image.getGraphics();                  // Ablauf
    schattenfenster.drawLine(x1, y1, e.getX(), e.getY());   // Ablauf
} finally {
    if (schattenfenster != null) schattenfenster.dispose(); // Aufräumen – läuft immer
}
```

Der `finally`-Block wird nach dem `try` (und nach einem eventuellen `catch`) **immer** ausgeführt. So wird die Ressource freigegeben, auch wenn mitten im Ablauf eine Exception fliegt. (Die `null`-Prüfung ist wichtig: Schlägt `getGraphics()` fehl, wäre `schattenfenster` noch `null`, und das `finally` würde selbst eine `NullPointerException` auslösen. Auch die Aufräumlogik muss fehlerfrei sein.)

Eleganter geht es mit **try-with-resources** für Klassen, die `AutoCloseable` implementieren – das `close()` ruft Java automatisch auf:

```java
try (BufferedWriter w = Files.newBufferedWriter(pfad)) {
    w.write(text);                       // Ablauf – kein finally nötig
} catch (IOException e) {
    System.out.println("Fehler: " + e.getMessage());   // Fehlerbehandlung
}
```

### Fehler übersetzen

```java
try {
    values[index] = value;
    index++;
} catch (ArrayIndexOutOfBoundsException e) {
    throw new StapelException("Overflow", e);   // low-level → fachlich
}
```

Die technische `ArrayIndexOutOfBoundsException` wird in die fachlich aussagekräftige `StapelException("Overflow")` umgewandelt, die Ursprungsursache bleibt als `cause` erhalten.

> **Beobachtung:** Im Beispiel wird `new Stapel<>(-10)` aufgerufen. `new Object[-10]` löst eine `NegativeArraySizeException` aus, die der Konstruktor in `StapelException("Init", e)` verpackt – das Programm endet sofort mit einem Stacktrace. Mit einer positiven Größe (z. B. `new Stapel<>(20)`) laufen die Pushes durch. Bei einer zu kleinen Größe käme es zu „Overflow".

### Exceptions und Zustand

In der ersten Fassung von `push` stand `values[index++] = value`. Das erhöht `index` auch dann, wenn das Schreiben fehlschlägt – der Stapel meldet „Overflow" und ist danach kaputt. Inzwischen ist das korrigiert: erst schreiben, dann `index++`. Die genaue Erklärung (Auswertungsreihenfolge) steht in Kapitel 27.5.

---

## 12. Rekursion

Eine Methode ist **rekursiv**, wenn sie sich selbst aufruft. Jede Rekursion braucht:

1. **Abbruchbedingung** (Basisfall) – sonst endlose Rekursion (`StackOverflowError`).
2. **Rekursionsschritt** – ein kleineres Teilproblem.

### Beispiel: Maximum eines Arrays

```java
int max(int[] data) {
    if (data.length == 0) return Integer.MIN_VALUE;      // Abbruch
    int ersterWert = data[0];
    int maxOfRest  = max(Arrays.copyOfRange(data, 1, data.length));   // Rest
    return ersterWert > maxOfRest ? ersterWert : maxOfRest;
}
```

**Idee:** Das Maximum von `[31, 75, 92, 4, 53]` ist das größere von `31` und dem Maximum von `[75, 92, 4, 53]`.

**Ablauf (vereinfacht):**

```
max([31,75,92,4,53])
 └ max([75,92,4,53])
    └ max([92,4,53])
       └ max([4,53])
          └ max([53])
             └ max([])  → Integer.MIN_VALUE
             53 > MIN_VALUE → 53
          4 vs 53       → 53
       92 vs 53         → 92
    75 vs 92            → 92
 31 vs 92               → 92
```

Das Ergebnis ist 92.

### Genutzte Bausteine

- `Arrays.copyOfRange(array, von, bis)` – kopiert einen Teil eines Arrays (von inklusive, bis exklusive).
- `Integer.MIN_VALUE` – kleinste `int`-Zahl, als „neutrales" Element für ein Maximum.
- **Ternärer Operator** `bedingung ? a : b` – kurze Form von `if/else` als Ausdruck.
- `System.out.printf("... %d", wert)` – formatierte Ausgabe; `%d` = ganze Zahl, `%s` = Text, `%f` = Kommazahl, `%n` = Zeilenumbruch.

### Rekursion vs. Schleife

Jede Rekursion lässt sich als Schleife schreiben. Diese Variante kopiert bei jedem Schritt das Array (Aufwand wächst quadratisch). Eine effizientere rekursive Version würde stattdessen einen Startindex übergeben.

Siehe `Tag2_01Rekursion/src/application/Main.java`.

---

## 13. Arrays

Ein **Array** ist eine Folge fester Länge von Elementen gleichen Typs.

```java
int[] values = {31, 75, 92, 4, 53};      // Array-Literal
int[] feld   = new int[2];               // 2 Elemente, mit 0 vorbelegt

feld[0] = 5;                             // Zugriff über Index (ab 0)
int laenge = feld.length;                // Attribut, keine Methode!
```

- Der Index beginnt bei **0**, das letzte Element hat Index `length - 1`.
- Ungültiger Index → `ArrayIndexOutOfBoundsException`.
- Negative Größe → `NegativeArraySizeException`.
- Die Länge ist nach dem Erzeugen unveränderlich.
- Arrays sind Objekte; Variablen enthalten nur Referenzen.

### Der Stapel als Array

`Stapel` verwaltet ein Array `values` und einen Zeiger `index` auf die nächste freie Stelle:

```
push(a): values[0]=a, index=1
push(b): values[1]=b, index=2
pop():   index=1, liefert values[1]=b     ← LIFO
```

**LIFO** = *Last In, First Out*: Das zuletzt abgelegte Element wird zuerst entnommen. Die Ausgabe in `Main` ist daher gegenüber der Eingabe umgekehrt.

### Schleifen

```java
for (int i = 0; i < 10; i++) { ... }       // Zählschleife
while (!stapel.isEmpty()) { ... }          // Bedingungsschleife
```

### Kontrollstrukturen im Projekt

| Konstrukt | Fundort |
|---|---|
| `if` | `Punkt.setX`, `Stapel.pop` |
| `for` | `Stapel`-Main (Schleife mit `push`) |
| `while` | `Stapel`-Main (`pop`), `MyListe.moveLast` |
| `?:` | `Tag2_01Rekursion` |

---

## 14. Grafische Oberfläche mit AWT

`SimpleWindow/src/gui/Fenster.java` zeigt ein minimales Fenster mit dem **AWT** (*Abstract Window Toolkit*), der ältesten Java-GUI-Bibliothek.

```java
public class Fenster extends Frame {
    private int counter = 0;

    public Fenster() {
        super("Ein schoenes Fenster");   // Titel über Oberklasse setzen
        setSize(300, 300);               // Breite x Höhe in Pixel
        setVisible(true);                // Fenster anzeigen
    }

    @Override
    public void paint(final Graphics g) {
        g.drawString("Hallo Fenster " + counter++, 100, 100);
        g.drawLine(20, 20, 200, 200);
        g.setColor(new Color(255, 200, 200));
        g.fillRect(20, 30, 50, 50);
    }

    public static void main(String[] args) {
        new Fenster();
    }
}
```

### Konzepte

| Konzept | Erklärung |
|---|---|
| `extends Frame` | Das eigene Fenster **ist ein** AWT-Fenster (Vererbung) |
| `paint(Graphics g)` | Wird vom System aufgerufen, wann immer das Fenster neu gezeichnet werden muss (Start, Verschieben, Größenänderung, Wiederherstellen) |
| `Graphics` | „Zeichenstift"-Objekt mit Methoden wie `drawString`, `drawLine`, `fillRect`, `setColor` |
| `Color(r, g, b)` | Farbe aus Rot-, Grün-, Blauanteil (je 0–255) |
| Koordinaten | Ursprung `(0,0)` oben links, x wächst nach rechts, y **nach unten** |
| Callback | Man ruft `paint` nicht selbst auf, sondern überschreibt es – das Framework ruft *dich* auf (*Hollywood-Prinzip*) |

### Beobachtung zum `counter`

`counter++` in `paint` zählt bei jedem Neuzeichnen hoch. Wenn du das Fenster verschiebst oder in der Größe änderst, siehst du „Hallo Fenster 1", „Hallo Fenster 2" usw. – ein schöner Beweis, dass `paint` mehrfach vom System aufgerufen wird.

### Hinweise

- `counter++` (Postfix) übergibt zuerst den alten Wert und erhöht danach.
- Das Fenster lässt sich nicht über das X schließen, da kein `WindowListener` registriert ist (siehe Kapitel 16 zu `dispose()`). Beenden kann man das Programm über die IDE (Stop-Button).
- Wie Fenster auf Tastatur und Maus reagieren, steht in Kapitel 15.
- In neuen Projekten verwendet man meist Swing (`JFrame`) oder JavaFX.

---

## 15. Ereignisse und Listener (Events)

Ab Tag 3 reagieren die Fenster auf Eingaben. Das Prinzip heißt **ereignisgesteuerte Programmierung**: Das Programm wartet, und das System ruft bei einem Ereignis (Taste, Mausklick …) passende Methoden auf.

### Das Beobachter-Muster (Listener)

1. Ein **Listener-Interface** legt fest, welche Methoden bei Ereignissen aufgerufen werden (`KeyListener`, `MouseListener`).
2. Die eigene Klasse **implementiert** dieses Interface.
3. Sie **registriert** sich bei der Komponente (`addKeyListener(this)`).
4. Tritt ein Ereignis auf, ruft die Komponente die passende Methode auf und übergibt ein **Event-Objekt** (`KeyEvent`, `MouseEvent`) mit Details.

```java
public class Fenster extends Frame implements KeyListener {

    private String message = "Hallo";

    public Fenster() {
        addKeyListener(this);        // "this" meldet sich selbst als Zuhörer an
        setSize(300, 300);
        setVisible(true);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        message = "Taste wurde gedrueckt";
        repaint();                   // Neuzeichnen anfordern
    }

    @Override public void keyTyped(KeyEvent e)    { }   // leer, aber Pflicht
    @Override public void keyReleased(KeyEvent e) { }
}
```

Siehe `Tag3_01SimpleEvent`.

### Pflicht zur Implementierung aller Methoden

Wer ein Interface implementiert, muss **alle** abstrakten Methoden bereitstellen. `KeyListener` hat drei, `MouseListener` fünf. Nicht benötigte bleiben deshalb leer (`{ }`). (Das AWT bietet auch *Adapter*-Klassen wie `MouseAdapter`, bei denen man nur überschreibt, was man braucht.)

### Die Listener im Projekt

| Interface | Methoden | Auslöser |
|---|---|---|
| `KeyListener` | `keyPressed`, `keyReleased`, `keyTyped` | Taste gedrückt / losgelassen / Zeichen getippt |
| `MouseListener` | `mouseClicked`, `mousePressed`, `mouseReleased`, `mouseEntered`, `mouseExited` | Mausaktionen und Betreten/Verlassen des Fensters |

Beispiel Maus (`Tag3_2MausIstRaus`):

```java
@Override
public void mouseEntered(MouseEvent e) {
    message = "Maus ist zuhaus";
    repaint();
}
@Override
public void mouseExited(MouseEvent e) {
    message = "Maus ist raus";
    repaint();
}
```

### Zustand ändern und `repaint()`

Der Ablauf ist immer gleich:

```
Ereignis → Listener-Methode ändert Attribute (Zustand) → repaint() → paint() zeichnet den neuen Zustand
```

- `paint` **zeichnet nur**, es verändert nichts. Der Zustand (`message`, `x`, `y`) steckt in Attributen.
- `repaint()` ruft `paint` nicht direkt auf, sondern bittet das System darum. Ohne `repaint()` würde sich die Anzeige nicht ändern.

### `this` als Listener

`addKeyListener(this)` funktioniert, weil `Fenster` selbst `KeyListener` ist. Ein Objekt kann dank Polymorphie überall dort übergeben werden, wo der Interface-Typ erwartet wird. (Alternativen: eigene Listener-Klasse, anonyme Klasse oder Lambda.)

### Event-Objekte

Das übergebene `KeyEvent e` liefert Informationen, z. B. `e.getKeyCode()` (welche Taste?). Bei `MouseEvent` gibt es u. a. `getX()` und `getY()`.

---

## 16. `switch`, `static import` und Fenster schließen

Das Projekt `Tag3_04KeyUebung` steuert ein Rechteck per Pfeiltasten:

```java
import static java.awt.event.KeyEvent.*;

@Override
public void keyPressed(KeyEvent e) {
    switch (e.getKeyCode()) {
        case VK_ESCAPE -> dispose();
        case VK_RIGHT  -> x++;
        case VK_LEFT   -> x--;
        case VK_DOWN   -> y++;
        case VK_UP     -> y--;
    }
    message = "Taste wurde gedrueckt";
    repaint();
}
```

### `switch` mit Pfeilsyntax

- Verzweigt anhand eines Wertes (`int`, `char`, `String`, `enum`).
- Die Schreibweise `case X -> anweisung;` (seit Java 14) hat **kein Durchfallen** (*fall-through*) und braucht kein `break`.
- Die ältere Variante mit `case X:` und `break;` läuft ohne `break` in den nächsten Fall weiter – eine klassische Fehlerquelle.
- `default ->` deckt „alle anderen Fälle" ab.
- Als **Ausdruck** liefert `switch` einen Wert: `String s = switch (n) { case 1 -> "eins"; default -> "viele"; };`

### `static import`

`import static java.awt.event.KeyEvent.*;` macht die statischen Elemente einer Klasse ohne Klassenname nutzbar: `VK_RIGHT` statt `KeyEvent.VK_RIGHT`. Praktisch für Konstanten, aber sparsam einsetzen, damit klar bleibt, woher ein Name kommt. Die `VK_...`-Werte (*Virtual Key*) sind `static final int`-Konstanten (Kapitel 6).

### Mehrere Variablen deklarieren

```java
private int x, y;      // zwei Attribute gleichen Typs
x = y = SIZE / 2;      // Mehrfachzuweisung (von rechts nach links)
```

### Fenster schließen: `dispose()`

`dispose()` gibt die Fensterressourcen frei und schließt das Fenster. Bei ESC beendet sich im Beispiel also das Fenster; läuft kein weiteres, endet auch das Programm. Das X in der Titelleiste funktioniert bei AWT erst mit einem `WindowListener`.

### Hinweis zu den Grenzen

`x++` und `y--` verschieben das Rechteck um 1 Pixel pro Tastendruck; es gibt keine Begrenzung auf das Fenster. Die Idee aus `Punkt.setX` (Kapitel 5) liefert dafür eine Lösung.

### `Tag3_05RechteckJagen`

Startpunkt für ein „Rechteck jagen"-Spiel (in Arbeit): ein 50×50-Rechteck startet in der Fenstermitte (`x = y = SIZE / 2`) und folgt der Maus – allerdings nur ein Zwanzigstel des Weges pro Mausbewegung, es „hinkt hinterher":

```java
public class Fenster extends Frame implements MouseMotionListener {
    @Override
    public void mouseMoved(final MouseEvent e) {
        x += (e.getX() - x) / 20;    // 5 % der Distanz zum Mauszeiger
        y += (e.getY() - y) / 20;
        repaint();
    }
    @Override public void mouseDragged(final MouseEvent e) { }   // Pflicht, aber leer
}
```

`MouseMotionListener` hat zwei Methoden: `mouseMoved` (Maus bewegt) und `mouseDragged` (bewegt **bei gedrückter Taste**). Mögliche nächste Schritte: Treffer erkennen, Rechteck vor der Maus „fliehen" lassen.

---

## 17. Initialisierungsreihenfolge und Überschreiben im Konstruktor

`Uebung/src/main/Main.java` ist ein Rätsel dazu, **in welcher Reihenfolge** Java Code ausführt:

```java
public class Main {
    public static void main(String[] args) {
        new B();
        new B();
    }
}
class A {
    static { System.out.println("A"); }
    public A() {
        System.out.println("B");
        foo();
    }
    public void foo() { System.out.println("Hier ist Foo von a"); }
}
class B extends A {
    public B() { System.out.println("C"); }
    public void foo() { System.out.println("Hier ist Foo von b"); }
}
```

**Ausgabe:**

```
A
B
Hier ist Foo von b
C
B
Hier ist Foo von b
C
```

### Erklärung

1. **Statischer Block von `A`** läuft einmal, wenn die Klasse zum ersten Mal geladen wird (beim ersten `new B()`, da `B` zuerst `A` braucht). Beim zweiten `new B()` nicht mehr – darum steht „A" nur einmal.
2. **Oberklassen-Konstruktor vor Unterklassen-Konstruktor:** Jeder Konstruktor beginnt implizit mit `super()`. Also läuft erst `A()` (Ausgabe „B"), dann der Rest von `B()` (Ausgabe „C").
3. **Dynamische Bindung im Konstruktor:** In `A()` steht `foo()`. Das Objekt ist aber bereits ein `B`, daher wird `B.foo()` aufgerufen – obwohl der Konstruktor von `B` noch nicht gelaufen ist!

### Reihenfolge allgemein

```
Klasse laden:  static-Initialisierung (Oberklasse → Unterklasse), einmalig
new:           Attribute mit Standardwerten → Oberklassen-Konstruktor → Attribut-Initialisierer → Unterklassen-Konstruktor
```

### Warnung

Rufe in Konstruktoren **keine überschreibbaren Methoden** auf. Die überschreibende Methode könnte auf Attribute der Unterklasse zugreifen, die noch nicht initialisiert sind (z. B. `null`). Mache die Methode `final` oder `private`.

Nebenbei zeigt das Beispiel: Mehrere Klassen dürfen in einer Datei stehen, aber nur eine darf `public` sein und muss so heißen wie die Datei.

---

## 18. Speicherverwaltung und `finalize`

Java verwaltet Speicher automatisch: Der **Garbage Collector** (GC) gibt Objekte frei, die nicht mehr erreichbar sind.

In `Schwein` steht:

```java
@Override
protected void finalize() throws Throwable {
    System.out.println("Quuiek");
    counter--;
}
```

`finalize()` wird (theoretisch) aufgerufen, kurz bevor der GC ein Objekt entsorgt. Der Zähler soll dann wieder sinken.

> **Wichtig:** `finalize()` ist seit Java 9 **deprecated** und wird in neueren Versionen entfernt. Es ist unzuverlässig (kein Zeitpunkt garantiert, evtl. nie aufgerufen). Moderne Alternativen: `try-with-resources` mit `AutoCloseable` bzw. `java.lang.ref.Cleaner`.

### Wertvolle Begriffe

- **Referenz:** Eine Variable eines Klassentyps enthält nur einen Verweis auf das Objekt.
- **`null`:** „Verweist auf nichts". Ein Zugriff darauf löst eine `NullPointerException` aus.
- **Stack/Heap:** lokale Variablen und Aufrufe liegen auf dem Stack, Objekte auf dem Heap.

---

## 19. Innere Klassen, anonyme Klassen und Adapter

Bisher hat das `Fenster` selbst den Listener implementiert (`implements KeyListener`) – mit vielen leeren Pflichtmethoden. `Tag3_07InnerClass` zeigt zwei bessere Wege.

### Adapter-Klassen

Ein **Adapter** (`KeyAdapter`, `MouseAdapter`, `WindowAdapter`) implementiert das Listener-Interface bereits mit lauter leeren Methoden. Man erbt davon und überschreibt nur, was man braucht.

### Anonyme Klasse

Eine Klasse ohne Namen, die genau an der Stelle definiert und instanziiert wird, wo man sie braucht:

```java
addKeyListener(new KeyAdapter() {
    @Override
    public void keyPressed(final KeyEvent e) {
        beenden();               // Zugriff auf die Methode des umgebenden Fensters
    }
});
```

Lesen: „Erzeuge ein Objekt einer namenlosen Unterklasse von `KeyAdapter`, die `keyPressed` überschreibt."

### Innere (Member-)Klasse

Eine Klasse **innerhalb** einer Klasse. Sie sieht alle Attribute und Methoden der äußeren Klasse – auch die `private`n:

```java
private class MyWindowListener extends WindowAdapter {
    @Override
    public void windowClosing(final WindowEvent e) {
        beenden();               // private Methode der äußeren Klasse
    }
}
...
addWindowListener(new MyWindowListener());
```

| Variante | Wann? |
|---|---|
| `this` als Listener | sehr kleine Beispiele, nur ein Ereignistyp |
| innere Klasse | Listener braucht einen Namen oder wird mehrfach genutzt |
| anonyme Klasse | kurzer, einmaliger Listener |
| Lambda | nur wenn das Interface **eine** Methode hat (`ActionListener`) – `KeyListener` hat drei, geht also nicht |

`windowClosing` löst das X-Problem aus Kapitel 14: Das Fenster lässt sich jetzt über das X schließen.

> **Polymorphie im Einsatz:** `addKeyListener` erwartet irgendein `KeyListener`. Ob Fenster, innere Klasse oder anonyme Klasse – *links der Typ* `KeyListener`, *rechts das Objekt*, das tatsächlich antwortet.

---

## 20. Zeichnen ins Bild: `BufferedImage` und Doppelpufferung

Problem: `paint` wird bei jedem Verschieben oder Verdecken des Fensters neu aufgerufen und zeichnet auf eine **leere** Fläche. Alles, was der Benutzer vorher gemalt hat, wäre weg – denn `paint` kennt nur den aktuellen Zustand.

Lösung (`tag3_06Linie`): Die Zeichnung wird in einem **Bild im Speicher** festgehalten. `paint` kopiert nur noch dieses Bild auf den Bildschirm.

```java
private BufferedImage image = new BufferedImage(SIZE, SIZE, BufferedImage.TYPE_INT_RGB);

@Override
public void paint(final Graphics g) {
    g.drawImage(image, 0, 0, this);          // nur anzeigen
}

@Override
public void mousePressed(final MouseEvent e)  { x1 = e.getX(); y1 = e.getY(); }   // Startpunkt merken

@Override
public void mouseReleased(final MouseEvent e) {
    Graphics schattenfenster = image.getGraphics();   // Zeichenstift fürs Bild
    try {
        schattenfenster.drawLine(x1, y1, e.getX(), e.getY());   // ins Bild zeichnen
    } finally {
        schattenfenster.dispose();                    // Stift freigeben
    }
    repaint();                                        // Bild neu anzeigen
}
```

Die Aufgabenverteilung:

| Methode | Aufgabe |
|---|---|
| `mousePressed` | Zustand merken (Startpunkt) |
| `mouseReleased` | Zustand ins **Bild** zeichnen |
| `paint` | Bild **anzeigen** – verändert nichts |

Das ist eine Variante der Regel aus Kapitel 15: *Ereignis → Zustand ändern → `repaint()` → `paint()` zeigt an.* Der Zustand ist hier das Bild selbst.

**Begriffe:** `BufferedImage` = Bild im Arbeitsspeicher mit Pixeln; `image.getGraphics()` = Zeichenstift, der in dieses Bild statt auf den Bildschirm malt (*Schattenfenster*, auch *Backbuffer*); `dispose()` gibt den Zeichenstift frei.

---

## 21. Projekt: Ein einfacher Paint-Klon

Im Projekt `PaintClone` fließt alles aus Tag 3 zusammen: Fenster, Maus-Ereignisse, innere Klassen und das Bild im Speicher (Kapitel 20). Neu sind ein **Menü** und ein **`enum`**.

Das Projekt besteht aus zwei Klassen:

| Klasse | Aufgabe |
|---|---|
| `PaintClone` | Das Fenster: hält das Bild, die gewählte Form und Farbe; zeichnet bei Mausereignissen |
| `MyMenuBar` | Die Menüleiste: „Datei", „Formen", „Farben" – ändert nur Form bzw. Farbe im Fenster |

### `enum` – eine feste Liste von Möglichkeiten

```java
public enum Form {LINIE, RECHTECK, OVAL, LOESCHEN;}

private Form form = LINIE;
```

Ein `enum` (*Aufzählungstyp*) ist eine Klasse mit einer **festen, abschließenden Menge von Objekten**. Mehr als diese vier Formen kann es nicht geben – anders als bei einem `int` oder `String`, wo sich jeder Tippfehler (`"Rechtek"`) einschleicht und erst zur Laufzeit auffällt.

- Die Werte schreibt man per Konvention in GROSSBUCHSTABEN (wie Konstanten).
- `Form` ist hier *innerhalb* von `PaintClone` definiert; von außen heißt sie deshalb `PaintClone.Form`.
- Mit `import static gui.PaintClone.Form.*;` (Kapitel 16) kann man kurz `LINIE` statt `PaintClone.Form.LINIE` schreiben.
- Vergleiche gehen sicher mit `==`, denn jeder Wert existiert genau einmal.
- Mehr zu `enum` – mit Attributen, Konstruktor und Methoden – in Kapitel 22.

### `switch` über ein `enum`

```java
switch (getForm()) {
    case LINIE    -> backbuffer.drawLine(r.x, r.y, r.width, r.height);
    case RECHTECK -> backbuffer.drawRect(links, oben, breite, hoehe);
    case OVAL     -> backbuffer.drawOval(links, oben, breite, hoehe);
    case LOESCHEN -> backbuffer.clearRect(links, oben, breite, hoehe);
}
```

Im `case` steht nur der Name des Wertes (`LINIE`), nicht `Form.LINIE` – der Compiler kennt den Typ ja schon aus `getForm()`.

### Das Menü: `MenuBar`, `Menu`, `MenuItem`

Ein AWT-Menü ist ein Baum aus drei Bausteinen:

```
MenuBar (Leiste oben im Fenster)
 ├─ Menu "Datei"   ── MenuItem "beenden"
 ├─ Menu "Formen"  ── MenuItem "Linie", "Rechteck", "Oval", ───, "Loeschen"
 └─ Menu "Farben"  ── MenuItem "weiss", "rot", "gruen", "blau", "pink"
```

```java
menu = new Menu("Formen");
item = new MenuItem("Linie");
item.addActionListener(new FormenListener(LINIE));   // was passiert beim Klick?
menu.add(item);                                     // Eintrag ins Menü
...
menu.addSeparator();                                // Trennlinie
add(menu);                                          // Menü in die Leiste
```

Im Fenster wird die Leiste mit `setMenuBar(new MyMenuBar(this));` gesetzt. `MyMenuBar` **erbt** von `MenuBar` – sie *ist* eine Menüleiste und baut sich in ihrem Konstruktor selbst zusammen.

### `ActionListener` – „es wurde etwas ausgelöst"

Ein Klick auf einen Menüeintrag erzeugt ein `ActionEvent`. Der zuständige Listener hat nur **eine** Methode:

```java
public void actionPerformed(ActionEvent e)
```

Deshalb braucht es hier keinen Adapter (Kapitel 19) – es gibt keine leeren Pflichtmethoden.

### Ein Listener, viele Einträge: Werte per Konstruktor

Statt für jede Form eine eigene Listener-Klasse zu schreiben, gibt es **eine** innere Klasse, die sich ihren Wert im Konstruktor merkt:

```java
private class FormenListener implements ActionListener {
    private final PaintClone.Form form;

    public FormenListener(final PaintClone.Form form) {
        this.form = form;
    }

    @Override
    public void actionPerformed(final ActionEvent e) {
        paintClone.setForm(form);
    }
}
```

`new FormenListener(LINIE)` und `new FormenListener(OVAL)` sind zwei **Objekte derselben Klasse** mit unterschiedlichem Zustand. Genauso funktioniert `FarbenListener` mit einer `Color`.

**Merksatz:** *Gleiches Verhalten, unterschiedliche Daten → eine Klasse, mehrere Objekte.*

Zum Vergleich: „beenden" ist ein Einzelfall und deshalb als **anonyme Klasse** direkt am Eintrag geschrieben.

### Wer kennt wen?

Die Menüleiste muss das Fenster ändern können. Darum bekommt sie es im Konstruktor übergeben und merkt es sich:

```java
private final PaintClone paintClone;

public MyMenuBar(final PaintClone paintClone) {
    this.paintClone = paintClone;
    ...
}
```

Die inneren Listener-Klassen dürfen dieses Attribut der äußeren Klasse direkt benutzen (`paintClone.setForm(form)`). Das Menü kennt nur die **Setter** des Fensters (Kapselung, Kapitel 5) – wie gezeichnet wird, entscheidet allein `PaintClone`.

### Zeichnen: Startpunkt, Endpunkt und die richtige Ecke

Der Maus-Listener merkt sich beim Drücken den Startpunkt und übergibt beim Loslassen Start- und Endpunkt:

```java
drawShape(new Rectangle(x, y, e.getX(), e.getY()));
```

Achtung: Hier wird `Rectangle` nur als „Tasche" für vier Zahlen benutzt – `width`/`height` enthalten den **Endpunkt**, nicht Breite und Höhe!

`drawRect` und `drawOval` erwarten aber die **linke obere Ecke** und eine **positive** Breite/Höhe. Zieht man von rechts unten nach links oben, wären Breite und Höhe negativ – es würde nichts gezeichnet. Deshalb:

```java
int links  = Math.min(r.x, r.width);
int oben   = Math.min(r.y, r.height);
int breite = Math.abs(r.width - r.x);
int hoehe  = Math.abs(r.height - r.y);
```

`Math.min` sucht die kleinere Koordinate (die linke/obere), `Math.abs` macht den Abstand positiv. Die Linie braucht das nicht – sie verbindet einfach zwei Punkte.

### Aufräumen mit `try`/`finally`

```java
Graphics backbuffer = null;
try {
    backbuffer = image.getGraphics();
    ...
} finally {
    if (backbuffer != null) {
        backbuffer.dispose();
    }
}
repaint();
```

Die Variable wird **vor** dem `try` mit `null` angelegt, damit sie im `finally` sichtbar ist. Schlägt schon `getGraphics()` fehl, ist sie noch `null` – daher die Prüfung, sonst gäbe es im `finally` zusätzlich eine `NullPointerException`.

### Vorschau beim Ziehen

Ohne Vorschau sieht man erst beim Loslassen, was entsteht. Mit Vorschau „wandert" die Form mit der Maus mit. Die Schwierigkeit: Die Vorschau darf **nicht ins Bild** gezeichnet werden – sonst bliebe bei jeder Mausbewegung eine Form hängen, und am Ende wäre das Bild voller „Geister".

Die Lösung sind **zwei Ebenen**:

| Ebene | Wo? | Wie lange? |
|---|---|---|
| Fertige Zeichnung | im `BufferedImage` | dauerhaft |
| Vorschau | nur auf dem Bildschirm, in `paint()` über das Bild gemalt | bis zum nächsten `repaint()` |

**1. Zustand für die Vorschau** – ein Attribut im Fenster:

```java
// null = es wird gerade nichts gezogen, also auch keine Vorschau anzeigen.
private Rectangle vorschau = null;
```

**2. Ein neues Ereignis: `mouseDragged`** – kommt bei *jeder* Mausbewegung mit gedrückter Taste:

```java
@Override
public void mouseDragged(final MouseEvent e) {
    vorschau = new Rectangle(x, y, e.getX(), e.getY());   // nur Zustand merken
    repaint();                                            // neu zeichnen lassen
}

@Override
public void mouseReleased(final MouseEvent e) {
    vorschau = null;                                      // Vorschau verwerfen
    drawShape(new Rectangle(x, y, e.getX(), e.getY()));   // endgültig ins Bild
}
```

`mouseDragged` gehört zum `MouseMotionListener`, nicht zum `MouseListener`. Weil `MouseAdapter` **beide** Interfaces implementiert, kann ein einziges Objekt für beide angemeldet werden:

```java
MyMouseListener mouseListener = new MyMouseListener();
addMouseListener(mouseListener);          // pressed, released
addMouseMotionListener(mouseListener);    // dragged
```

**3. `paint` zeigt beide Ebenen an:**

```java
@Override
public void paint(final Graphics g) {
    g.drawImage(image, 0, 0, this);       // 1. fertige Zeichnung
    if (vorschau != null) {               // 2. Vorschau darüber
        g.setColor(getFarbe());
        zeichneForm(g, vorschau);
    }
}
```

Bei jedem `repaint()` übermalt Schritt 1 die alte Vorschau, Schritt 2 malt die neue. Darum bleiben keine Geister stehen.

**4. Zeichenlogik nur einmal: `zeichneForm(Graphics g, Rectangle r)`**

Vorschau und endgültige Form sehen gleich aus – nur das **Ziel** ist anders. Deshalb steckt das `switch` über die Formen jetzt in einer eigenen Methode, die den Zeichenstift als Parameter bekommt:

| Aufruf | Stift | Ergebnis |
|---|---|---|
| `zeichneForm(backbuffer, r)` in `drawShape` | Stift des Bildes | dauerhaft im Bild |
| `zeichneForm(g, vorschau)` in `paint` | Stift des Bildschirms | nur sichtbar bis zum nächsten Neuzeichnen |

Das ist wieder Polymorphie: *Links der Typ (`Graphics`), rechts das Objekt* – einmal ein Bild-Stift, einmal ein Bildschirm-Stift. `zeichneForm` weiß nicht und muss nicht wissen, wohin es malt.

**5. Flackern vermeiden: `update` überschreiben**

```java
@Override
public void update(final Graphics g) {
    paint(g);
}
```

`repaint()` ruft nicht direkt `paint`, sondern `update` auf. Die geerbte Version von `update` **löscht zuerst das ganze Fenster** mit der Hintergrundfarbe und ruft dann `paint`. Beim Ziehen passiert das viele Male pro Sekunde – das Bild blinkt kurz schwarz auf, es *flackert*. Da unser Bild die ganze Fläche ohnehin überdeckt, ist das Löschen überflüssig, und wir lassen es weg.

### Ablauf im Überblick

```
Menü "Rechteck" → FormenListener.actionPerformed → paintClone.setForm(RECHTECK)
Maus drücken    → mousePressed  → Startpunkt merken
Maus ziehen     → mouseDragged  → vorschau merken → repaint()
                                → update() → paint(): Bild + Vorschau anzeigen
Maus loslassen  → mouseReleased → vorschau = null
                                → drawShape(...) → zeichneForm ins Bild → repaint()
                                                 → paint() zeigt das Bild an
```

---

## 22. Aufzählungstypen (`enum`) mit Eigenschaften

Im Paint-Klon (Kapitel 21) war ein `enum` nur eine Liste von Namen. Das Projekt `Tag4_01Enums` zeigt, dass ein `enum` **eine vollwertige Klasse** ist: mit Attributen, Konstruktor und Methoden.

Das Projekt besteht aus zwei Klassen:

| Klasse | Aufgabe |
|---|---|
| `kalender.Monat` | Der Aufzählungstyp: zwölf Monate, jeder kennt seine Anzahl Tage |
| `main.Main` | Probiert alles aus, was man mit einem `enum` machen kann |

### Der Aufzählungstyp `Monat`

```java
public enum Monat {

    JANUAR(31),
    FEBRUAR(28),   // fest vorgegeben, Schaltjahre werden bewusst nicht berücksichtigt
    MAERZ(31),
    ...
    DEZEMBER(31);              // Semikolon beendet die Liste der Werte

    private final int tage;    // Eigenschaft jedes Monats

    Monat(final int tage) {    // Konstruktor – automatisch private
        this.tage = tage;
    }

    public int getTage() {
        return tage;
    }
}
```

Die wichtigsten Regeln:

| Regel | Erklärung |
|---|---|
| Werte stehen **ganz oben** | Erst die Liste der Werte, abgeschlossen mit `;`, danach Attribute, Konstruktor, Methoden. |
| `JANUAR(31)` ruft den Konstruktor | Das entspricht gedanklich `new Monat(31)`. Jeder Wert wird **genau einmal** beim Laden der Klasse erzeugt. |
| Der Konstruktor ist immer `private` | Auch ohne Schlüsselwort. Von außen kann niemand `new Monat(...)` schreiben – es bleibt bei zwölf Monaten. |
| Attribute sind meist `final` | Die Tage eines Monats ändern sich nie. Darum gibt es nur einen Getter, keinen Setter (Kapselung, Kapitel 5). |
| Keine Umlaute im Namen | `MAERZ` statt `MÄRZ` – Umlaute wären zwar erlaubt, sind aber auf manchen Systemen unpraktisch (vgl. `LOESCHEN` im Paint-Klon). |

**Merksatz:** *Ein `enum` ist eine Klasse, die ihre Objekte selbst und abschließend aufzählt.*

### Eigene Methoden

Ein `enum` darf beliebige Methoden haben. In `Monat` stehen drei Beispiele:

```java
public int getNummer() {
    return ordinal() + 1;                        // JANUAR -> 1, DEZEMBER -> 12
}

public Monat naechster() {
    Monat[] alle = values();
    return alle[(ordinal() + 1) % alle.length];  // nach DEZEMBER wieder JANUAR
}

public int getQuartal() {
    return ordinal() / 3 + 1;                    // ganzzahlige Division
}
```

- `ordinal()` liefert die **Position** in der Liste, beginnend bei **0**. Deshalb `+ 1` für die Monatsnummer.
- `% alle.length` (Rest der Division, *Modulo*) macht aus 12 wieder 0 – so „springt" der Dezember auf den Januar.
- `ordinal() / 3` ist eine **ganzzahlige** Division: 0, 1, 2 → 0; 3, 4, 5 → 1 usw.

### Was jedes `enum` geschenkt bekommt

Der Compiler erzeugt für jedes `enum` einige Methoden automatisch:

| Methode | Ergebnis | Beispiel |
|---|---|---|
| `values()` | Array mit allen Werten in Deklarationsreihenfolge | `Monat.values()` → `[JANUAR, …, DEZEMBER]` |
| `valueOf(String)` | Wert zum Namen | `Monat.valueOf("MAI")` → `MAI` |
| `name()` / `toString()` | Name des Wertes als Text | `Monat.MAI.toString()` → `"MAI"` |
| `ordinal()` | Position, ab 0 | `Monat.MAI.ordinal()` → `4` |
| `compareTo(...)` | Vergleich nach Position | `MAERZ.compareTo(JUNI)` → `-3` |

### Alle Werte durchlaufen

```java
int summe = 0;
for (Monat m : Monat.values()) {
    System.out.printf("%2d. %-10s %d Tage, Quartal %d%n",
            m.getNummer(), m, m.getTage(), m.getQuartal());
    summe += m.getTage();
}
System.out.println("Tage im Jahr: " + summe);   // 365
```

`values()` liefert ein ganz normales Array (Kapitel 13), daher funktioniert die bekannte for-each-Schleife. Im Format steht `%-10s` für „Text, 10 Zeichen breit, linksbündig" – so stehen die Spalten sauber untereinander.

### Vom Text zum Wert: `valueOf`

```java
Monat aus = Monat.valueOf("MAI");    // klappt

try {
    Monat.valueOf("Mai");            // Groß-/Kleinschreibung stimmt nicht!
} catch (IllegalArgumentException e) {
    System.out.println("Fehler: " + e.getMessage());
}
```

Gibt es keinen Wert mit genau diesem Namen, wirft `valueOf` eine `IllegalArgumentException` (unchecked, Kapitel 11). Bei Benutzereingaben sollte man das also abfangen.

### Vergleichen mit `==`

```java
if (monat == Monat.FEBRUAR) { ... }
```

Bei normalen Objekten vergleicht `==` nur, ob es **dasselbe** Objekt ist – für Inhalte nimmt man `equals`. Bei einem `enum` gibt es jeden Wert aber nur **ein einziges Mal**. Deshalb ist `==` hier richtig und sicher.

### `switch`-Ausdruck über ein `enum`

```java
private static String jahreszeit(final Monat m) {
    return switch (m) {
        case DEZEMBER, JANUAR, FEBRUAR -> "Winter";
        case MAERZ, APRIL, MAI -> "Frühling";
        case JUNI, JULI, AUGUST -> "Sommer";
        case SEPTEMBER, OKTOBER, NOVEMBER -> "Herbst";
    };
}
```

- `switch` liefert hier einen **Wert** (*switch-Ausdruck*), der direkt mit `return` zurückgegeben wird. Achtung: Semikolon nach der schließenden Klammer.
- Mehrere Werte in einem `case` werden mit Komma getrennt.
- Ein `default` ist **nicht nötig**: Der Compiler weiß, dass es genau zwölf Monate gibt, und prüft, dass alle abgedeckt sind. Fehlt einer, gibt es einen Compilerfehler – ein großer Vorteil gegenüber `int` oder `String`.

### Ausgabe des Programms (Ausschnitt)

```
FEBRUAR
28
2
MAERZ
JANUAR
--------------------------
 1. JANUAR     31 Tage, Quartal 1
 2. FEBRUAR    28 Tage, Quartal 1
 ...
12. DEZEMBER   31 Tage, Quartal 4
Tage im Jahr: 365
--------------------------
MAI hat 31 Tage
Fehler: No enum constant kalender.Monat.Mai
--------------------------
Es ist Februar.
-3
--------------------------
JANUAR: Winter
...
```

---

## 23. Lambdas und Methodenreferenzen

> Projekte: `Tag4_04Lamda` (Grundidee, `Supplier`), `Tag4_03Collcections` (`forEach` auf einem `HashSet`), `PaintClone` (Lambda statt anonymer Klasse im Menü). Kleine Vorgriffe gab es schon in `Tag1_01First` (Kapitel 8 und 10).

Seit Java 8 kann man **Verhalten** – also ein Stück Code – wie einen Wert in eine Variable stecken, an eine Methode übergeben oder aus einer Methode zurückgeben. Das Werkzeug dafür ist der *Lambda-Ausdruck*.

### Von der anonymen Klasse zum Lambda

Im Paint-Klon (Kapitel 21) wurde der Menüpunkt „beenden" zuerst mit einer anonymen Klasse (Kapitel 19) versorgt:

```java
item.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(final ActionEvent e) {
        paintClone.dispose();
    }
});
```

Von diesen sechs Zeilen ist eigentlich nur eine interessant: `paintClone.dispose();`. Alles andere – `new ActionListener()`, `@Override`, `public void actionPerformed` – weiß der Compiler ohnehin, denn `addActionListener` erwartet einen `ActionListener`, und der hat **genau eine** Methode. Also reicht:

```java
item.addActionListener(e -> paintClone.dispose());
```

So steht es jetzt in `PaintClone/src/gui/MyMenuBar.java` (die alte Fassung ist dort zum Vergleich auskommentiert).

Lies das Lambda so: *„Gegeben ein `e`, tue `paintClone.dispose()`."* Das `e` ist der Parameter von `actionPerformed` (das `ActionEvent`); wir brauchen ihn hier nicht, müssen ihn aber hinschreiben, weil die Methode einen Parameter hat.

Ebenso kann ein Menüpunkt die Form direkt setzen, ganz ohne eigene `FormenListener`-Klasse:

```java
item.addActionListener(e -> paintClone.setForm(RECHTECK));
```

> **Merksatz:** Ein Lambda ist eine anonyme Klasse, bei der man nur noch den **Rumpf der einen Methode** hinschreibt.

### Die Syntax

```
(Parameter) -> Ausdruck
(Parameter) -> { Anweisungen; }
```

| Form | Beispiel | Bedeutung |
|---|---|---|
| kein Parameter | `() -> 42` | liefert 42 |
| ein Parameter | `s -> System.out.println(s)` | Klammern dürfen weg |
| mehrere Parameter | `(a, b) -> a + b` | Klammern sind Pflicht |
| mehrere Anweisungen | `x -> { x++; return x; }` | geschweifte Klammern und `return` |

Die Typen der Parameter schreibt man meist nicht hin – der Compiler leitet sie aus dem erwarteten Interface ab.

### Funktionale Interfaces – das „Gefäß" für ein Lambda

Ein Lambda hat für sich allein keinen Typ. Es braucht immer ein Ziel: ein Interface mit **genau einer** abstrakten Methode (ein *funktionales Interface*, siehe `@FunctionalInterface` in Kapitel 8). `ActionListener`, `Comparator` und unser eigenes `Document` sind solche Interfaces.

Für die häufigsten Fälle bringt Java fertige Interfaces im Paket `java.util.function` mit:

| Interface | Methode | nimmt | liefert | Beispiel |
|---|---|---|---|---|
| `Supplier<T>` | `get()` | nichts | ein `T` | `() -> 42` |
| `Consumer<T>` | `accept(T)` | ein `T` | nichts | `s -> System.out.println(s)` |
| `Function<T, R>` | `apply(T)` | ein `T` | ein `R` | `s -> s.length()` |
| `Predicate<T>` | `test(T)` | ein `T` | `boolean` | `n -> n > 10` |

Eselsbrücke: Der *Supplier* liefert (wie ein Lieferant), der *Consumer* verbraucht (wie ein Verbraucher), die *Function* macht aus etwas etwas anderes, das *Predicate* beantwortet eine Ja/Nein-Frage.

### Ein Lambda als Rückgabewert: `Tag4_04Lamda`

```java
private void run() {
    System.out.println(myFunc().get());   // 52
}

private Supplier<Integer> myFunc() {
    int x = 10;
    Supplier<Integer> retval = () -> 42 + x;
    return retval;
}
```

Was passiert hier?

1. `myFunc()` rechnet **nichts** aus. Sie baut nur ein Lambda und gibt es zurück – sozusagen ein „Rezept", wie man später etwas ausrechnet.
2. Erst `get()` in `run()` führt das Rezept aus: `42 + 10` = `52`.
3. Bemerkenswert: Wenn `get()` aufgerufen wird, ist `myFunc` längst beendet und die lokale Variable `x` eigentlich weg. Das Lambda hat sich den Wert von `x` aber **eingefangen** (engl. *capture*). So ein Lambda samt eingefangenen Werten nennt man auch *Closure*.

### Eingefangene Variablen müssen „effektiv final" sein

```java
int x = 10;
Supplier<Integer> s = () -> 42 + x;
x = 11;            // Compilerfehler!
```

Eine lokale Variable, die ein Lambda benutzt, darf danach (und davor) nicht mehr verändert werden. Man muss sie nicht `final` schreiben, sie muss sich nur so verhalten – *effektiv final*. Grund: Das Lambda hat eine **Kopie** des Wertes. Dürfte man `x` später ändern, wäre unklar, welcher Wert gemeint ist.

Für Attribute gilt das nicht: Im Paint-Beispiel ist `paintClone` ein Attribut von `MyMenuBar`; das Lambda greift darüber auf das aktuelle Objekt zu.

### Methodenreferenz `Klasse::methode`

Tut ein Lambda nichts anderes, als **eine vorhandene Methode** mit seinem Parameter aufzurufen, gibt es eine noch kürzere Schreibweise:

| Lambda | Methodenreferenz |
|---|---|
| `s -> System.out.println(s)` | `System.out::println` |
| `s -> s.fuettern()` | `Schwein::fuettern` |
| `s -> s.getName()` | `Schwein::getName` |

```java
Comparator.comparing(Schwein::getName);   // "Vergleiche Schweine anhand ihres Namens" (Kapitel 10)
```

### `forEach` – die Schleife als Methode: `Tag4_03Collcections`

Jede Collection hat die Methode `forEach`, die ein `Consumer` erwartet und ihn für jedes Element aufruft:

```java
Set<Schwein> pigs = new HashSet<>();
pigs.add(new Schwein("Babe", 12));
pigs.add(new Schwein("Piggy", 10));
pigs.add(new Schwein("Piggy", 10));   // Duplikat – wird nicht aufgenommen
pigs.add(new Schwein("Rudi", 9));

pigs.forEach(System.out::println);        // Methodenreferenz
pigs.forEach(s -> System.out.println(s)); // dasselbe als Lambda
pigs.forEach(s -> s.fuettern());          // jedes Schwein wird 1 kg schwerer
pigs.forEach(System.out::println);        // jetzt mit neuem Gewicht
```

Gleichwertig mit der bekannten Schleife:

```java
for (Schwein s : pigs) {
    s.fuettern();
}
```

Zwei Beobachtungen am Rande:

- Das zweite „Piggy" landet nicht in der Menge, weil `Schwein` `equals` **und** `hashCode` überschreibt (Name und Gewicht gleich → gleiches Schwein). Ein `HashSet` braucht beide Methoden; ohne sie wären es zwei verschiedene Objekte.
- Die Reihenfolge der Ausgabe ist bei einem `HashSet` **nicht** festgelegt – anders als beim `TreeSet` (Kapitel 10).

### Wann Lambda, wann Klasse?

| Situation | Empfehlung |
|---|---|
| kurzes Verhalten, eine Methode, wird nur hier gebraucht | Lambda |
| es gibt schon eine passende Methode | Methodenreferenz |
| mehrere Methoden (z. B. `KeyListener`, `MouseListener`) | Adapter + anonyme/innere Klasse (Kapitel 19) |
| der Listener braucht eigene Attribute oder wird oft mit unterschiedlichen Werten benutzt (`FormenListener(LINIE)`) | eigene (innere) Klasse – oder ein Lambda, das den Wert einfängt |

---

## 24. Streams – ein erster Einblick

> Projekt: `Tag4_05Streams`. Hier nur die Grundidee; Streams sind ein großes Thema für später.

Ein *Stream* ist ein **Fließband** für die Elemente einer Collection. Man legt die Elemente aufs Band, lässt sie durch mehrere Stationen laufen (filtern, umwandeln, anschauen …) und sammelt am Ende das Ergebnis ein. Jede Station bekommt ihr Verhalten als Lambda oder Methodenreferenz – deshalb kommen Streams erst nach den Lambdas.

### Das Beispiel

```java
var list = List.of("Eins", "zwei", "drei", "vier", "Hallo Welt");

list.stream()                      // 1. Elemente aufs Band legen
    .peek(System.out::println)     // 2. Station: jedes Element anschauen (ausgeben)
    .toList();                     // 3. Ende des Bandes: Ergebnis als Liste einsammeln
```

Neu sind zwei Kleinigkeiten:

- `List.of(...)` erzeugt bequem eine **unveränderliche** Liste. `add` darauf führt zu einer `UnsupportedOperationException`.
- `var` lässt den Compiler den Typ der lokalen Variablen selbst bestimmen (hier `List<String>`). Das spart Tipparbeit, der Typ steht trotzdem fest.

### Zwischenschritte und Endschritt

| Art | Beispiele | liefert |
|---|---|---|
| Zwischenoperation | `filter`, `map`, `peek`, `sorted` | wieder einen Stream (nächste Station) |
| Endoperation | `toList`, `forEach`, `count` | ein Ergebnis – danach ist der Stream „verbraucht" |

Die wichtigste Regel: **Ohne Endoperation passiert gar nichts.** Streams sind *faul* (engl. *lazy*): Die Stationen werden erst abgearbeitet, wenn am Ende jemand das Ergebnis abholt. Probiere es aus:

```java
list.stream().peek(System.out::println);           // gibt NICHTS aus
list.stream().peek(System.out::println).toList();  // gibt alle fünf Wörter aus
```

Das Fließband läuft erst an, wenn am Ende jemand wartet.

### Ein kleiner Ausblick

Typisch sieht ein Stream so aus – jede Zeile eine Station:

```java
List<String> kurz = list.stream()
        .filter(s -> s.length() <= 4)   // Predicate: nur kurze Wörter durchlassen
        .map(String::toUpperCase)       // Function: jedes Wort umwandeln
        .toList();                      // [EINS, ZWEI, DREI, VIER]
```

Zum Vergleich die gleiche Aufgabe klassisch:

```java
List<String> kurz = new ArrayList<>();
for (String s : list) {
    if (s.length() <= 4) {
        kurz.add(s.toUpperCase());
    }
}
```

Beides ist richtig. Der Stream beschreibt eher **was** passieren soll, die Schleife **wie**. Im Projekt liegt außerdem schon eine Methode `isPrime` bereit – damit lassen sich später z. B. Primzahlen aus einem Zahlen-Stream herausfiltern (siehe Übungsideen).

---

## 25. Eine einfache Gameloop: `Tag4_06BouncingBall`

> Projekt: `Tag4_06BouncingBall` – ein Ball fliegt durchs Fenster, prallt an den Wänden ab und fällt unten heraus: „Game over".

### Warum eine Schleife statt Listener?

Bisher waren alle Programme **ereignisgesteuert**: Sie haben gewartet, bis der Benutzer etwas tut (Taste, Maus, Menü), und erst dann reagiert (Kapitel 15). Ein Spiel muss aber auch dann weiterlaufen, wenn niemand etwas tut – der Ball fliegt ja von allein. Dafür gibt es die *Gameloop*: eine Schleife, die immer wieder dieselben zwei Schritte ausführt.

```java
private void gameloop() {
    while (!gameover) {
        calculateScene();   // 1. Rechnen: Wo ist alles jetzt?
        renderScene();      // 2. Zeichnen: Zeig es an.
        pause();            // 3. kurz warten (siehe unten)
    }
    System.out.println("und Tschuess ....");
}
```

Ein Durchlauf der Schleife ergibt ein Bild, einen *Frame* (wie beim Daumenkino).

> **Merksatz:** Erst rechnen, dann zeichnen – und nie beides vermischen.

### Die Spielobjekte: `Item` und `Ball`

Alles, was im Spiel herumfliegt, ist ein `Item`. Die abstrakte Basisklasse kennt Position und Größe (als `Rectangle`) und verlangt von jeder Unterklasse, dass sie sich selbst zeichnen kann:

```java
public abstract class Item {
    protected final Rectangle bounds;

    public Item(int x, int y, int breite, int hoehe) {
        bounds = new Rectangle(x, y, breite, hoehe);
    }

    public abstract void draw(Graphics g);   // jedes Item weiß selbst, wie es aussieht

    public boolean beruehrt(Item other) {    // für später: Kollision
        return bounds.intersects(other.bounds);
    }
    // ... getX(), getY(), getBreite(), getHoehe(), setPosition(...)
}
```

- `abstract class`: Von `Item` selbst kann man kein Objekt erzeugen – es ist nur der gemeinsame Bauplan. `abstract void draw(...)` hat keinen Rumpf; jede (nicht abstrakte) Unterklasse **muss** sie überschreiben.
- `protected`: Unterklassen (wie `Ball`) dürfen direkt auf `bounds` zugreifen, fremde Klassen nicht.
- Hier zeigt sich der Unterschied zum Interface (Kapitel 8): Eine abstrakte Klasse darf **Attribute und fertige Methoden** mitbringen.

Der `Ball` ergänzt Farbe und Richtung:

```java
public class Ball extends Item {
    private final Color farbe;
    private int xRichtung;   // Pixel pro Frame nach rechts (negativ = nach links)
    private int yRichtung;   // Pixel pro Frame nach unten (negativ = nach oben)

    public void bewegen() {
        bounds.translate(xRichtung, yRichtung);   // Position um (dx, dy) verschieben
    }

    public void xRichtungUmkehren() { xRichtung = -xRichtung; }
    public void yRichtungUmkehren() { yRichtung = -yRichtung; }

    @Override
    public void draw(Graphics g) {
        g.setColor(farbe);
        g.fillOval(bounds.x, bounds.y, bounds.width, bounds.height);
    }
}
```

„Abprallen" ist also nichts anderes als: **Vorzeichen der Richtung umdrehen.**

### Schritt 1: Rechnen

```java
private void calculateScene() {
    ball.bewegen();
    Insets rand = getInsets();                // Rahmen und Titelleiste des Fensters
    if (ball.getX() <= rand.left || ball.getX() + ball.getBreite() >= SIZE - rand.right)
        ball.xRichtungUmkehren();             // linke oder rechte Wand
    if (ball.getY() <= rand.top)
        ball.yRichtungUmkehren();             // Decke (unter der Titelleiste!)
    if (ball.getY() > SIZE) {
        gameover = true;                      // unten raus
    }
}
```

Der Ball weiß nichts vom Fenster. Das Spiel fragt seine Position ab und entscheidet, was passiert. Rechts muss man die Breite des Balls mitrechnen, denn `getX()` ist die **linke** obere Ecke.

`getInsets()` liefert die Ränder, die das Betriebssystem vom Fenster belegt – vor allem die Titelleiste oben (ca. 30 Pixel). Die Koordinate `y = 0` liegt **unter** der Titelleiste. Ohne diese Korrektur prallt der Ball erst ab, wenn er schon halb hinter der Titelleiste verschwunden ist.

### Schritt 2: Zeichnen mit `BufferStrategy`

In Kapitel 20 haben wir die Doppelpufferung selbst gebaut (`BufferedImage` als „Schattenfenster"). Für Spiele bringt AWT das fertig mit:

```java
createBufferStrategy(2);   // im Konstruktor, NACH setVisible(true)
```

```java
private void renderScene() {
    Graphics g = null;
    try {
        g = getBufferStrategy().getDrawGraphics();   // Stift für den unsichtbaren Puffer
        g.clearRect(0, 0, getWidth(), getHeight());  // alten Frame löschen
        ball.draw(g);                                // der Ball zeichnet sich selbst
        if (gameover) {
            g.setColor(Color.BLACK);                 // sonst in der zuletzt gesetzten Farbe (rot)
            g.drawString("Game over", 100, 100);
        }
    } finally {
        if (g != null) {
            g.dispose();
        }
    }
    getBufferStrategy().show();                      // Puffer sichtbar machen
}
```

- `2` heißt: zwei Puffer – einer wird angezeigt, in den anderen wird gezeichnet. `show()` tauscht sie. So sieht man nie ein halb fertiges Bild, es flackert nicht.
- `createBufferStrategy` funktioniert erst, wenn das Fenster sichtbar ist – deshalb steht es nach `setVisible(true)`.
- Hier wird **nicht** `repaint()`/`paint()` benutzt. Die Gameloop zeichnet selbst, *aktiv*, so oft sie will. (Bei Listenern sagen wir dem System nur „bitte neu zeichnen" und es ruft irgendwann `paint` auf – *passiv*.)
- `try`/`finally` mit `null`-Prüfung kennen wir aus dem Paint-Klon (Kapitel 21).

### Der Start

```java
public static void main(String[] args) {
    new MyGame().gameloop();
}
```

Der Konstruktor baut Fenster und Ball, `gameloop()` läuft dann im `main`-Thread, bis `gameover` wahr ist.

Damit sich das Fenster schließen lässt, meldet der Konstruktor einen `WindowAdapter` an (Kapitel 19):

```java
addWindowListener(new WindowAdapter() {
    @Override
    public void windowClosing(final WindowEvent e) {
        System.exit(0);
    }
});
```

Hier reicht `dispose()` nicht: Die Gameloop läuft im `main`-Thread weiter und würde danach in ein nicht mehr vorhandenes Fenster zeichnen. `System.exit(0)` beendet das ganze Programm.

### Warum „primitiv"?

Ohne Pause liefe die Schleife **so schnell, wie der Rechner kann**: Auf einem schnellen Rechner flöge der Ball schneller als auf einem langsamen, und ein Prozessorkern wäre dauerhaft ausgelastet. Deshalb wartet die Schleife nach jedem Bild kurz:

```java
private void pause() {
    try {
        Thread.sleep(PAUSE_MS);   // PAUSE_MS = 16 → ca. 60 Bilder pro Sekunde
    } catch (InterruptedException e) {
        gameover = true;
    }
}
```

`Thread.sleep` kann eine *checked* `InterruptedException` werfen (Kapitel 11) – deshalb das `try`/`catch`.

„Primitiv" bleibt die Schleife trotzdem: Die 16 ms Pause kommen **zusätzlich** zur Rechen- und Zeichenzeit. Echte Spiele messen die vergangene Zeit (`System.nanoTime()`) und bewegen die Objekte abhängig davon – dann läuft das Spiel überall gleich schnell.

---

## 26. Projekt: Eine verkettete Liste (`Tag5_01KettenDemo`)

> Projekt: `Tag5_01KettenDemo` – eine selbst gebaute, doppelt verkettete Liste mit Cursor, bedient über ein Konsolenmenü. Pakete: `collection` (Interface `Liste`, Klasse `ListeImpl`), `client` (`ListenClient`), `application` (`Main`), `de.gothaer.tiere` (`Schwein`).

Bisher haben wir Listen und Mengen aus der Java-Bibliothek benutzt (`TreeSet`, `HashSet`, `List.of`). Hier bauen wir eine Liste **selbst** – und lernen dabei, was Referenzen wirklich sind.

### Die Idee: Kettenglieder statt Array

Der `Stapel` (Kapitel 13) speichert seine Elemente in einem Array: feste Größe, Elemente liegen nebeneinander. Eine *verkettete Liste* besteht dagegen aus einzelnen Objekten, den **Kettengliedern**. Jedes Glied trägt einen Wert und kennt seinen Vorgänger und seinen Nachfolger:

```java
private class Kettenglied {
    Kettenglied vor;    // Referenz auf das vorige Glied (oder null)
    Kettenglied nach;   // Referenz auf das nächste Glied (oder null)
    Object data;        // der eigentliche Wert
}
```

Die Liste selbst merkt sich nur zwei Referenzen:

```java
private Kettenglied start;   // das erste Glied
private Kettenglied akt;     // der Cursor: das "aktuelle" Glied
```

Eine Liste mit drei Schweinen sieht im Speicher so aus:

```
 start             akt
   │                 │
   ▼                 ▼
┌───────────┐    ┌───────────┐    ┌───────────┐
│ vor: null │◄───┤ vor       │◄───┤ vor       │
│ data: A   │    │ data: B   │    │ data: C   │
│ nach      ├───►│ nach      ├───►│ nach: null│
└───────────┘    └───────────┘    └───────────┘
```

Vorteile gegenüber dem Array: Die Liste kann beliebig wachsen, und Einfügen/Löschen in der Mitte verschiebt keine anderen Elemente – es werden nur ein paar Referenzen umgehängt. Nachteil: Um zum zehnten Element zu kommen, muss man sich zehnmal weiterhangeln.

### Der Punkt als Dereferenzierungsoperator

Der Code von `ListeImpl` besteht fast nur aus Zeilen wie dieser:

```java
akt.vor.nach = akt.nach;
```

Um sie zu verstehen, muss man genau wissen, was der **Punkt** tut.

**1. Eine Variable enthält nicht das Objekt, sondern eine Referenz.** `akt` ist kein Kettenglied, sondern ein Zettel, auf dem steht, *wo* ein Kettenglied liegt (Kapitel 18: Referenz). Das Objekt selbst liegt irgendwo im Speicher (im *Heap*).

**2. Der Punkt heißt: „Folge der Referenz und nimm dort …".** `akt.data` bedeutet: *Gehe zu dem Objekt, auf das `akt` zeigt, und lies dort das Feld `data`.* Dieses „der Referenz folgen" heißt **Dereferenzieren**. In C schreibt man dafür `(*akt).data` oder `akt->data`; Java kennt nur den Punkt und versteckt das `*` – gemeint ist dasselbe.

**3. Ketten werden von links nach rechts gelesen.** Jeder Punkt ist ein weiterer Sprung:

```
akt.vor.nach
│   │   └─ 3. ... und dort das Feld nach
│   └───── 2. dort das Feld vor lesen → wieder eine Referenz, der wir folgen ...
└───────── 1. der Referenz akt folgen → Glied B
```

`akt.vor.nach` ist also „das `nach`-Feld **des Vorgängers** des aktuellen Glieds" – geklammert `(akt.vor).nach`.

**4. Links vom `=` wird nur der letzte Teil geschrieben.** Bei einer Zuweisung werden alle Punkte *vor* dem letzten Namen nur zum **Hinlaufen** benutzt (gelesen), geschrieben wird ausschließlich das Feld ganz rechts:

```java
akt.vor.nach = akt.nach;
// links:  zu B laufen, weiter zu A laufen → in A das Feld nach überschreiben
// rechts: zu B laufen, dort nach lesen    → Referenz auf C
// Ergebnis: A.nach zeigt jetzt auf C – B wird übersprungen
```

**5. Mit Punkt oder ohne Punkt – der entscheidende Unterschied.**

| Anweisung | Was ändert sich? | Wer merkt es? |
|---|---|---|
| `akt = akt.nach;` | Nur der Zettel `akt` zeigt auf ein anderes Glied. Kein Objekt wird verändert. | niemand außer dem, der `akt` liest |
| `akt.nach = neu;` | Das **Objekt**, auf das `akt` zeigt, bekommt einen neuen Nachfolger. | **alle**, die eine Referenz auf dieses Objekt haben |

> **Merksatz:** Ohne Punkt links vom `=` biegst du deinen eigenen Zeiger um. Mit Punkt links vom `=` veränderst du das Objekt, auf das er zeigt.

`moveNext()` (`akt = akt.nach`) verschiebt nur den Cursor, die Liste bleibt unverändert. `remove()` dagegen ändert mit `akt.vor.nach = ...` die Glieder selbst – die Kette ist danach anders.

**6. Jeder Punkt ist eine mögliche `NullPointerException`.** Steht links vom Punkt `null`, gibt es nichts, dem man folgen könnte. Deshalb prüft `ListeImpl` vor jedem Zugriff, ob die Referenz existiert:

| Methode | Zugriff | Was garantiert, dass links vom Punkt nicht `null` steht? |
|---|---|---|
| `get()`, `update()` | `akt.data` | vorher `if (isEmpty()) return ...;` |
| `moveNext()` | `akt.nach` | `isEol()` ist `true` auch bei leerer Liste |
| `remove()`, Mitte | `akt.vor.nach`, `akt.nach.vor` | Fälle „erstes" und „letztes" Glied sind schon abgehandelt – also gibt es Vorgänger **und** Nachfolger |
| `isEol()` | `akt.nach` | `isEmpty() \|\| ...` – siehe Kurzschluss unten |

Besonders elegant ist `isEol()`:

```java
return isEmpty() || akt.nach == null;
```

`||` wertet **kurzschlüssig** aus: Ist die Liste leer, steht das Ergebnis schon fest (`true`), und der rechte Teil mit dem gefährlichen Punkt wird gar nicht mehr ausgeführt. Vertauscht man die beiden Seiten, stürzt `isEol()` bei leerer Liste ab.

`isBol()` braucht keinen Schutz, weil es gar nicht dereferenziert:

```java
return start == akt;   // vergleicht nur die Zettel, nicht die Objekte – geht auch mit null
```

**7. Der Punkt bei Methoden und Klassen.** Auch ein Methodenaufruf liefert oft eine Referenz, der der nächste Punkt folgt:

```java
liste.get().ifPresentOrElse(...);
// liste → Objekt ListeImpl → get() liefert ein Optional → dessen Methode ifPresentOrElse
```

Bei `System.out.println(...)` sind es zwei verschiedene Punkte: `System.out` greift auf ein **statisches** Feld der *Klasse* `System` zu (keine Dereferenzierung, die Klasse ist ja kein Objekt); `out` ist dann eine Referenz auf ein `PrintStream`-Objekt, und `.println` folgt ihr. Ebenso ist der Punkt in Paketnamen (`de.gothaer.tiere`) nur ein Trennzeichen.

### Die Operationen Schritt für Schritt

**Anhängen (`append`):**

```java
Kettenglied neu = new Kettenglied(value);
if (isEmpty()) {
    start = neu;              // erstes Glied überhaupt
} else {
    moveLast();               // Cursor ans Ende laufen lassen
    akt.nach = neu;           // altes letztes Glied zeigt nach vorn auf neu
    neu.vor = akt;            // neu zeigt zurück auf das alte letzte Glied
}
akt = neu;                    // Cursor auf das neue Glied
```

Bei einer doppelt verketteten Liste muss man **immer beide Richtungen** verbinden – vergisst man eine, kommt man vorwärts an, aber nicht mehr zurück.

**Löschen in der Mitte (`remove`):**

```java
akt.vor.nach = akt.nach;   // Vorgänger überspringt B nach vorn
akt.nach.vor = akt.vor;    // Nachfolger überspringt B nach hinten
moveNext();                // Cursor auf den Nachfolger
```

```
vorher:  A ⇄ B ⇄ C          nachher:  A ⇄ C        B zeigt noch auf A und C,
                   akt=B                   akt=C   aber niemand zeigt mehr auf B
```

Dass `moveNext()` nach dem Ausketten noch funktioniert, liegt daran, dass `B.nach` weiterhin auf C zeigt – geändert wurden nur A und C. Auf B selbst zeigt danach keine Referenz mehr; der Garbage Collector räumt es weg (Kapitel 18). Ein `delete` wie in C gibt es in Java nicht.

**Die Sonderfälle** – nur ein Glied, erstes Glied, letztes Glied – stehen in `remove()` **vor** dem allgemeinen Fall. Sie sind genau die Fälle, in denen `akt.vor` oder `akt.nach` `null` wäre.

### Mehrfachzuweisung

```java
start = akt = null;
```

Die Zuweisung wird **von rechts nach links** ausgewertet: Erst `akt = null`, und das Ergebnis dieses Ausdrucks (`null`) wird dann `start` zugewiesen. Beide Referenzen sind danach `null` – die Liste ist leer.

### Das Interface `Liste` und `default`-Methoden

`Liste` beschreibt eine Liste mit **Cursor**: Man arbeitet immer mit dem aktuellen Element (`get`, `update`, `remove`) und bewegt den Cursor (`moveNext`, `movePrevious`, `moveFirst`, `moveLast`). `isBol()`/`isEol()` (*begin/end of list*) melden, ob der Cursor am Anfang bzw. Ende steht.

`moveFirst` und `moveLast` lassen sich allein aus `movePrevious`/`moveNext` bauen – deshalb stehen sie als `default`-Methoden (Kapitel 8) schon im Interface:

```java
default boolean moveLast() {
    if (isEmpty()) return false;
    while (moveNext());       // leerer Schleifenrumpf: laufen, solange es geht
    return true;
}
```

Das Semikolon hinter `while (...)` ist hier Absicht: Die ganze Arbeit steckt in der Bedingung `moveNext()`, die den Cursor bewegt und `false` liefert, sobald es nicht mehr weitergeht.

`ListeImpl` **überschreibt** `moveFirst`, weil sie mit `start` eine Abkürzung kennt: `akt = start;` statt durch die ganze Liste zu laufen. `moveLast` wird nicht überschrieben – es gibt keine Referenz aufs Ende, also läuft auch `append` jedes Mal einmal durch die ganze Liste (siehe Übungsideen).

### Rückgabewerte statt Exceptions, `Optional` statt `null`

Der `Stapel` meldet Fehler mit Exceptions (Kapitel 11). `Liste` wählt einen anderen Weg: Die Methoden liefern `boolean` („hat es geklappt?"). Beides ist legitim; Exceptions eignen sich für echte Ausnahmen, Rückgabewerte für erwartbare Situationen wie „Liste ist leer".

`get()` liefert ein `Optional<Object>` – eine Schachtel, die entweder einen Wert enthält oder leer ist. So kann der Aufrufer nicht vergessen, den Fall „kein Element" zu behandeln:

```java
liste.get().ifPresentOrElse(
        System.out::println,                              // Wert da
        () -> System.out.println("Kein Schwein vorhanden")); // leer
```

### Der Client: `ListenClient`

Der Client benutzt nur das Interface (`private final Liste liste = new ListeImpl();` – *programmieren gegen Schnittstellen*, Kapitel 8) und kennt keine Kettenglieder. Neu sind darin:

- **`Scanner`** liest Eingaben von der Tastatur (`scanner.nextLine()`).
- **Textblock** `"""..."""` für das mehrzeilige Menü – Zeilenumbrüche werden übernommen, kein `\n` und kein `+` nötig.
- **`printf`** mit Platzhaltern: `%s` für einen Wert, `%n` für den Zeilenumbruch.
- **`Integer.parseInt`** wirft bei Unsinn eine `NumberFormatException`; der Client macht daraus `-1` („Ungültige Auswahl").
- `do { ... } while (auswahl != 0);` – die Schleife läuft mindestens einmal, damit das Menü überhaupt erscheint.

### Kapselung der inneren Klasse

`Kettenglied` ist eine `private` innere Klasse (Kapitel 19). Niemand außerhalb von `ListeImpl` kann sie sehen. Deshalb darf man hier ausnahmsweise auf Getter und Setter verzichten und direkt `akt.nach` schreiben – die Kapselung (Kapitel 5) findet eine Ebene höher statt: Die *Liste* gibt ihre Glieder nie nach außen, sondern nur die Daten.

> **Tipp für Fortgeschrittene:** Eine nicht-statische innere Klasse trägt in jedem Objekt eine versteckte Referenz auf das äußere Objekt (`ListeImpl.this`). `Kettenglied` braucht diese nicht – `private static class Kettenglied` wäre etwas schlanker. Bei `MyMenuBar.FormenListener` im Paint-Klon wird die versteckte Referenz dagegen gebraucht: Darüber erreicht der Listener `paintClone`.

---

## 27. Knifflige Stellen vertieft

Dieses Kapitel greift Stellen auf, an denen im Kurs die meisten Fragen kamen, und erklärt sie gründlicher.

### 27.1 Referenz und Objekt: Was wird eigentlich kopiert?

```java
Schwein a = new Schwein("Babe");
Schwein b = a;            // KEIN neues Schwein! Nur der Zettel wird kopiert.
b.fuettern();
System.out.println(a.getGewicht());   // 11 – a und b zeigen auf dasselbe Tier
```

`new` erzeugt ein Objekt. Eine Zuweisung `b = a` kopiert nur die Referenz. Es gibt danach ein Schwein und zwei Zettel.

Dasselbe passiert beim **Methodenaufruf**. Java übergibt immer eine *Kopie* des Wertes (*call by value*) – bei Objekten ist dieser Wert die Referenz:

```java
void maesten(Schwein s) {
    s.fuettern();              // wirkt: s zeigt auf DASSELBE Schwein wie der Aufrufer
    s = new Schwein("Rudi");   // wirkt NICHT nach außen: nur die lokale Kopie des Zettels
}
```

Das ist wieder der Merksatz aus Kapitel 26: Mit Punkt wird das gemeinsame Objekt verändert, ohne Punkt nur die eigene Variable.

### 27.2 `==` oder `equals`?

| | vergleicht | Beispiel |
|---|---|---|
| `==` | die **Referenzen**: Ist es *dasselbe* Objekt? | `isBol()`: `start == akt` |
| `equals` | den **Inhalt**: Sind die Objekte *gleich*? | zwei Schweine „Piggy", 10 kg |

```java
String s1 = new String("Hallo");
String s2 = new String("Hallo");
s1 == s2        // false – zwei Objekte
s1.equals(s2)   // true  – gleicher Inhalt
```

Ausnahmen, bei denen `==` richtig ist: primitive Typen (`int`, `double`, …), `null`-Prüfungen und `enum`-Werte (Kapitel 22), weil es jeden davon nur einmal gibt.

Ohne Überschreiben erbt eine Klasse `equals` von `Object` – und das macht nichts anderes als `==`. Deshalb muss `Schwein` `equals` selbst überschreiben, wenn zwei Schweine mit gleichem Namen und Gewicht als „gleich" gelten sollen.

### 27.3 `equals` und `hashCode` gehören zusammen

Ein `HashSet` (Kapitel 23) sucht ein Element in zwei Schritten:

1. Mit `hashCode()` wird ausgerechnet, in welcher **Schublade** das Objekt liegen müsste.
2. Nur in dieser Schublade wird mit `equals()` verglichen.

Daraus folgt der **Vertrag**: *Wenn `a.equals(b)`, dann muss `a.hashCode() == b.hashCode()` sein.* Wer nur `equals` überschreibt, landet mit zwei „gleichen" Schweinen in verschiedenen Schubladen – das `HashSet` nimmt beide auf. Deshalb erzeugt IntelliJ (*Generate → equals() and hashCode()*) immer beide zusammen, und ein `record` (Kapitel 1, `Tag4_02Records`) bringt beide automatisch mit.

### 27.4 Vorsicht: Objekte im `HashSet` nachträglich ändern

In `Tag4_03Collcections` werden die Schweine gefüttert, **während** sie im `HashSet` liegen:

```java
pigs.forEach(s -> s.fuettern());
```

Das Gewicht geht aber in `hashCode()` ein. Nach dem Füttern hat jedes Schwein einen neuen Hashwert – liegt aber noch in der **alten** Schublade. Das Set findet es nicht mehr:

```java
Schwein babe = new Schwein("Babe", 12);
pigs.add(babe);
pigs.contains(babe);   // true
babe.fuettern();
pigs.contains(babe);   // false – obwohl es genau dieses Objekt ist!
pigs.remove(babe);     // false – lässt sich nicht mehr entfernen
pigs.add(babe);        // klappt – jetzt ist Babe ZWEIMAL in der Menge
```

(Ausprobiert: Die Menge enthält danach zweimal `Schwein{name='Babe', gewicht=13}`.)

> **Regel:** Felder, die in `equals`/`hashCode` eingehen, dürfen sich nicht ändern, solange das Objekt in einem `HashSet` (oder als Schlüssel in einer `HashMap`) liegt. Am sichersten sind unveränderliche Objekte – wie ein `record`.

Das `TreeSet` hat dasselbe Problem mit `compareTo`: Ändert sich das Sortierkriterium, steht das Element an der falschen Stelle im Baum.

### 27.5 Auswertungsreihenfolge: der Fehler in `Stapel.push`

Ursprünglich stand im Stapel:

```java
values[index++] = value;
```

Java wertet eine Array-Zuweisung in dieser Reihenfolge aus:

1. das Array (`values`),
2. den Index (`index++` → liefert den alten Wert **und erhöht `index` sofort**),
3. die rechte Seite (`value`),
4. **erst jetzt** die Prüfung, ob der Index gültig ist.

Ist der Stapel voll, fliegt in Schritt 4 eine `ArrayIndexOutOfBoundsException` – aber `index` ist in Schritt 2 schon erhöht worden. Der Stapel meldet „Overflow" und ist danach **kaputt**: Das nächste `pop()` greift auf `values[10]` zu und stürzt mit einer unbehandelten Exception ab.

Die korrigierte Fassung trennt Schreiben und Weiterzählen:

```java
try {
    values[index] = value;   // schlägt das fehl ...
    index++;                 // ... wird diese Zeile nie erreicht
} catch (ArrayIndexOutOfBoundsException e) {
    throw new StapelException("Overflow", e);
}
```

Außerdem wird jetzt nur noch die Exception gefangen, die wirklich gemeint ist. Ein `catch (Exception e)` würde auch ganz andere Fehler in „Overflow" umdeuten.

> **Merksatz:** Eine Methode, die eine Exception wirft, soll das Objekt so zurücklassen, wie sie es vorgefunden hat. Erst prüfen bzw. schreiben, **dann** den Zustand weiterschalten.

### 27.6 Kurzschluss: `&&` und `||` als Wächter

`&&` und `||` werten die rechte Seite nur aus, wenn sie noch etwas am Ergebnis ändern kann:

| Ausdruck | rechte Seite wird übersprungen, wenn … |
|---|---|
| `a && b` | `a` falsch ist (Ergebnis steht fest: falsch) |
| `a \|\| b` | `a` wahr ist (Ergebnis steht fest: wahr) |

Das nutzt man als **Null-Wächter**:

```java
if (schwein != null && schwein.getGewicht() > 10) { ... }
return isEmpty() || akt.nach == null;      // ListeImpl.isEol()
```

Die Reihenfolge ist dabei entscheidend: Erst die Prüfung, dann der Punkt. (`&` und `|` ohne Verdopplung werten immer beide Seiten aus – als Wächter ungeeignet.)

### 27.7 Wer kennt wen? Innere Klassen und Lambdas

Ein Objekt einer (nicht-statischen) inneren Klasse kennt immer das äußere Objekt, in dem es erzeugt wurde. Deshalb kann `FormenListener` in `MyMenuBar` einfach `paintClone.setForm(form)` schreiben – ausgeschrieben heißt das `MyMenuBar.this.paintClone.setForm(form)`: zwei Dereferenzierungen, erst zum äußeren `MyMenuBar`-Objekt, dann zum `PaintClone`.

Ein Lambda (Kapitel 23) fängt Werte dagegen ein, wenn es erzeugt wird. Lokale Variablen müssen dafür *effektiv final* sein – sonst wäre unklar, welcher Wert gemeint ist. Attribute sind ausgenommen, weil das Lambda sie über `this` erreicht, also wieder über eine Referenz.

### 27.8 Wo stand das noch?

| Knifflige Stelle | Kapitel |
|---|---|
| Ablauflogik und Fehlerbehandlungslogik trennen | 11 |
| Polymorphie: *Links der Typ, rechts das Objekt* | 7 |
| Überschriebene Methode im Konstruktor der Oberklasse | 17 |
| `paint()` nicht selbst aufrufen, sondern `repaint()` | 14, 15 |
| `try`/`finally` mit `null`-Prüfung beim Aufräumen | 11, 20 |
| Lambdas brauchen ein funktionales Interface | 8, 23 |
| Streams sind faul | 24 |

---

## 28. Kleine Stolpersteine in den Beispielen

Beim Lesen des Codes fallen ein paar Stellen auf, an denen man viel lernen kann:

| Stelle | Beobachtung |
|---|---|
| `Tag1_02Geometrie` und `tag1_03Stapel` | `Punkt` und `Kreis` existieren doppelt (Copy-Paste). Besser: gemeinsame Bibliothek/Modul. |
| `Tag1_01First` vs. `tag1_03Stapel` | Zwei verschiedene `Schwein`-Klassen (mit/ohne `Comparable`). |
| `Kreis(double, double)` | Reihenfolge der Parameter ist bei überladenen Konstruktoren leicht zu verwechseln (siehe Kapitel 4). |
| `FehlerDemo` | Die Division durch 0 wird nie erreicht, weil vorher bereits die Array-Exception auftritt. Tausche die Zeilen, um beide Fälle zu sehen. |
| `Stapel(-10)` | Bricht sofort mit `StapelException("Init")` ab (siehe Kapitel 11). |
| `Stapel.push` | ~~`index++` wurde auch bei Fehlern erhöht~~ – **behoben**, siehe Kapitel 27.5. |
| `Tag3_*/Fenster.java` | Vier Projekte mit gleich benannter Klasse `gui.Fenster` – jeweils ein eigenes Projekt. |
| `Tag3_04KeyUebung` | Leere `keyTyped`/`keyReleased` sind Pflicht; `message` wird bei jeder Taste überschrieben; das Rechteck kann das Fenster verlassen. |
| `Uebung` | Aufruf einer überschriebenen Methode im Oberklassen-Konstruktor (Kapitel 17). |
| `tag3_06Linie` | Linie wird erst beim Loslassen gezeichnet (keine Vorschau); Klassenname `gui.Fenster` wieder doppelt. |
| `Tag3_07InnerClass` | Auskommentierte Variante `MyKeyListener` zeigt die Alternative zur anonymen Klasse; `dispose()` beendet das Programm nur, wenn kein anderes Fenster offen ist. |
| `Tag3_05RechteckJagen` | `mouseDragged` ist leer – das Rechteck bewegt sich nur bei *nicht* gedrückter Taste. `paint` hat kein `setColor`/`fillRect`, es wird nur der Rahmen gezeichnet. |
| `PaintClone` | `Rectangle` transportiert Start- und Endpunkt statt Breite/Höhe – funktioniert, ist aber irreführend (eigene Klasse oder vier Parameter wären klarer). „Loeschen" setzt auf die Hintergrundfarbe des Bildes (schwarz) zurück. Bei sehr schnellem Ziehen kann es trotz `update`-Trick leicht flackern (echte Abhilfe: auch die Vorschau erst in ein zweites Bild zeichnen). |
| `Tag4_01Enums` | Februar hat fest 28 Tage – Schaltjahre fehlen bewusst. `ordinal()` hängt an der Reihenfolge im Quelltext: Wer die Werte umsortiert, ändert `getNummer()` und `getQuartal()`. `toString()` liefert `MAERZ`, nicht „März" – für schöne Ausgaben bräuchte es ein zweites Attribut. |
| `PaintClone` (Lambdas) | ~~Der Menüpunkt „Rechteck" setzte per Lambda `LINIE`~~ – **behoben**. Die Imports `ActionEvent`/`ActionListener` werden noch für die inneren Klassen gebraucht. |
| `Tag4_04Lamda` | `Function` und `Consumer` sind importiert, aber (noch) unbenutzt; ebenso die leere Methode `peter(String)` – sie würde als `Consumer<String>` passen: `Consumer<String> c = this::peter;`. |
| `Tag4_05Streams` | ~~`isPrime` lieferte für 0 und 1 `true`~~ – **behoben**. `Collectors`, `IntStream`, `Stream` sind importiert, aber unbenutzt. `peek` ist eigentlich zum Debuggen gedacht – zum Ausgeben nimmt man `forEach`. |
| `Tag4_06BouncingBall` | **Behoben:** Pause in der Gameloop, Fenster lässt sich schließen, Titelleiste wird berücksichtigt (`getInsets()`), Tippfehler `renderScender` → `renderScene`. Offen: `beruehrt` ist vorbereitet, aber noch unbenutzt; das Tempo hängt weiterhin leicht von der Rechenzeit ab (Kapitel 25). |
| `Tag4_03Collcections` | `fuettern()` ändert das Gewicht, während die Schweine im `HashSet` liegen – danach findet das Set sie nicht mehr (Kapitel 27.4). |
| `Tag5_01KettenDemo` | `append` läuft jedes Mal durch die ganze Liste (`moveLast`), weil es keine Referenz aufs Ende gibt. `Liste` speichert `Object` statt eines Typparameters – beim Herausholen wäre ein Cast nötig. „Ändern" fragt erst nach dem Namen und meldet dann „Liste leer". Javadoc-Tippfehler im Interface sind **behoben** (`isEol` sprach vom „ersten" Satz). |
| Ordnernamen | Uneinheitlich (`tag1_03Stapel` vs. `Tag1_01First`) – auf case-sensitiven Systemen (Linux) unangenehm. |

### Übungsideen

1. Schreibe in `Tag1_01First` eine Klasse, die `MyListe` (Methode `empty()`) implementiert (z. B. auf Basis eines Arrays).
2. Ergänze in `Stapel` eine Methode `peek()`, die das oberste Element liefert, ohne es zu entfernen.
3. Schreibe die rekursive Funktion `max` so um, dass sie keine Array-Kopien erzeugt (Startindex als Parameter).
4. Erweitere `Document` um `speichern()` und implementiere beide Methoden in `Word` und `Excel`. Was passiert mit `@FunctionalInterface`?
5. Gib `Kreis` eine Methode `flaeche()` (π · r²) und überschreibe `toString`.
6. Füge `Fenster` einen `WindowListener` hinzu, der das Programm beim Schließen beendet.
7. Sortiere `TreeSet<Schwein>` absteigend nach Gewicht (`Comparator.reversed()`).
8. Fange in `FehlerDemo` beide Exceptions getrennt in zwei `try`-Blöcken.
9. Begrenze in `Tag3_04KeyUebung` das Rechteck auf das Fenster.
10. Lass in `Tag3_05RechteckJagen` das Rechteck per `MouseListener` zu einer Zufallsposition springen (`Math.random()`), sobald man hineinklickt.
11. Ergänze `Tag3_01SimpleEvent` um einen `WindowListener`, der beim Schließen `System.exit(0)` aufruft.
12. Ergänze `PaintClone` um gefüllte Formen (`fillRect`, `fillOval`) – neue Werte im `enum` und neue Menüeinträge.
13. Füge in `PaintClone` einen Menüpunkt „Alles löschen" hinzu, der das ganze Bild leert.
14. Baue in `PaintClone` einen Freihand-Stift ein: neuer `enum`-Wert `STIFT`, der in `mouseDragged` direkt ins Bild zeichnet (und dann den Startpunkt nachzieht).
15. Ergänze `Monat` um eine Methode `getTage(int jahr)`, die im Schaltjahr für den Februar 29 liefert (Schaltjahr: durch 4 teilbar, aber nicht durch 100 – außer durch 400).
16. Gib `Monat` ein zweites Attribut `anzeigename` ("März") und überschreibe `toString()`.
17. Schreibe ein `enum Wochentag` mit einer Methode `istWochenende()`.
18. Ersetze in `PaintClone` alle `FormenListener`- und `FarbenListener`-Objekte durch Lambdas. Kann man die beiden inneren Klassen danach löschen?
19. Schreibe in `Tag4_04Lamda` eine Methode, die ein `Predicate<Integer>` „ist gerade" zurückgibt, und teste es mit `test(4)` und `test(7)`.
20. Gib in `Tag4_05Streams` nur die Wörter aus, die mit einem Kleinbuchstaben beginnen (`filter` + `forEach`).
21. Erzeuge mit `IntStream.rangeClosed(2, 100)` die Zahlen von 2 bis 100 und gib mit `filter(this::isPrime)` nur die Primzahlen aus.
22. Baue in `Tag4_06BouncingBall` ein `Thread.sleep(16)` in die Gameloop ein und einen `WindowListener`, der `gameover = true` setzt.
23. Ergänze einen Schläger (`class Schlaeger extends Item`), der der Maus folgt (Kapitel 16, `Tag3_05RechteckJagen`). Trifft der Ball den Schläger (`beruehrt`), wird `yRichtungUmkehren()` aufgerufen – fertig ist ein kleines Pong.
24. Gib `ListeImpl` eine zweite Referenz `ende` auf das letzte Glied, sodass `append` und `moveLast` nicht mehr durch die ganze Liste laufen müssen. Welche Methoden müssen `ende` mitpflegen?
25. Ergänze `Liste` um `insert(Object value)`, das **vor** dem Cursor einfügt. Zeichne vorher auf, welche vier Referenzen umgehängt werden.
26. Mache `Liste` generisch (`Liste<T>`, `Optional<T> get()`), wie den `Stapel` in Kapitel 9.
27. Schreibe für die Liste eine Methode `size()` – einmal mit Zähler-Attribut, einmal durch Abzählen der Kette.
28. Zeige das `HashSet`-Problem aus Kapitel 27.4 in einem eigenen Programm und behebe es mit einem `record`.

---

## 29. Glossar

| Begriff | Bedeutung |
|---|---|
| **Klasse** | Bauplan für Objekte |
| **Objekt / Instanz** | Konkretes Exemplar einer Klasse |
| **Attribut / Feld** | Variable innerhalb einer Klasse |
| **Methode** | Funktion innerhalb einer Klasse |
| **Konstruktor** | Spezielle Methode zum Initialisieren eines Objekts |
| **Überladen (Overloading)** | Gleicher Methodenname, verschiedene Parameter |
| **Überschreiben (Overriding)** | Methode der Oberklasse in der Unterklasse neu implementieren |
| **Vererbung** | Unterklasse übernimmt Eigenschaften der Oberklasse (`extends`) |
| **Polymorphie** | *Links der Typ (was ich darf), rechts das Objekt (was passiert).* Ein Aufruf, viele Verhaltensweisen |
| **Kapselung** | Verbergen von Attributen hinter Methoden (`private` + Getter/Setter) |
| **Interface** | Vertrag aus Methodenköpfen (`implements`) |
| **Generics** | Klassen/Methoden mit Typparametern (`<T>`) |
| **Exception** | Objekt, das einen Fehlerfall beschreibt |
| **Ablauflogik** | Der Weg, wenn alles gut geht (`try`-Block, Methodenrumpf) |
| **Fehlerbehandlungslogik** | Was bei Problemen geschieht (`catch`, `finally`) – getrennt vom Ablauf |
| **`finally`** | Aufräumcode, der immer läuft |
| **try-with-resources** | `try (Ressource r = ...)` – schließt `AutoCloseable` automatisch |
| **Adapter** | Listener-Klasse mit leeren Methoden, von der man erbt (`KeyAdapter`) |
| **Anonyme Klasse** | Namenlose Klasse, an Ort und Stelle definiert und instanziiert |
| **Innere Klasse** | Klasse in einer Klasse, sieht auch deren `private`-Elemente |
| **`mouseDragged`** | Ereignis des `MouseMotionListener`: Maus wird mit gedrückter Taste bewegt |
| **`update`** | Wird von `repaint()` aufgerufen, löscht standardmäßig das Fenster und ruft `paint` – überschreiben gegen Flackern |
| **`BufferedImage`** | Bild im Speicher, in das man mit `Graphics` zeichnen kann |
| **checked / unchecked** | Exceptions mit bzw. ohne Behandlungspflicht |
| **Rekursion** | Methode ruft sich selbst auf |
| **LIFO** | Last In, First Out (Stapel/Stack) |
| **Lambda** | Anonyme Funktion `(x) -> ...`; Kurzform einer anonymen Klasse mit genau einer Methode |
| **Funktionales Interface** | Interface mit genau einer abstrakten Methode – Zieltyp eines Lambdas (`Supplier`, `Consumer`, `Function`, `Predicate`, `ActionListener`) |
| **Effektiv final** | Lokale Variable, die nach der Zuweisung nie geändert wird – nur solche darf ein Lambda benutzen |
| **Closure** | Lambda samt der Werte, die es aus seiner Umgebung eingefangen hat |
| **Stream** | „Fließband" über die Elemente einer Collection: Zwischenoperationen (`filter`, `map`, `peek`) und eine Endoperation (`toList`, `forEach`) |
| **lazy (faul)** | Ein Stream arbeitet erst, wenn eine Endoperation das Ergebnis abholt |
| **`record`** | Kompakte, unveränderliche Datenklasse; Konstruktor, Zugriffsmethoden, `equals`, `hashCode`, `toString` erzeugt der Compiler |
| **Gameloop** | Endlosschleife eines Spiels: rechnen, zeichnen, wiederholen |
| **`BufferStrategy`** | Eingebaute Doppelpufferung von AWT: in den unsichtbaren Puffer zeichnen, mit `show()` anzeigen |
| **Abstrakte Klasse** | Klasse mit `abstract`, von der man keine Objekte erzeugen kann; darf abstrakte Methoden ohne Rumpf enthalten, die Unterklassen überschreiben müssen |
| **Dereferenzieren** | Einer Referenz zum Objekt folgen – in Java mit dem Punkt (`akt.nach`) |
| **Heap** | Speicherbereich, in dem die Objekte liegen; Variablen enthalten nur Referenzen darauf |
| **Verkettete Liste** | Liste aus Kettengliedern, die sich gegenseitig referenzieren (`vor`, `nach`) |
| **Cursor** | Zeiger auf das aktuelle Element einer Liste (`akt`) |
| **`NullPointerException`** | Laufzeitfehler beim Dereferenzieren von `null` |
| **Kurzschlussauswertung** | `&&`/`\|\|` werten die rechte Seite nur aus, wenn nötig – nutzbar als Null-Wächter |
| **call by value** | Java übergibt immer Kopien – bei Objekten eine Kopie der Referenz |
| **`hashCode`** | Zahl, mit der `HashSet`/`HashMap` die „Schublade" eines Objekts bestimmen; gleiche Objekte (`equals`) brauchen gleichen Hashcode |
| **`Optional`** | Schachtel, die einen Wert enthält oder leer ist – Alternative zu `null` als Rückgabe |
| **Textblock** | Mehrzeiliges String-Literal `"""..."""` |
| **`protected`** | Sichtbar für Unterklassen (und das eigene Paket), nicht für alle |
| **Methodenreferenz** | Kurzform `Klasse::methode` |
| **Paket (package)** | Namensraum zur Gruppierung von Klassen |
| **JVM** | Java Virtual Machine – führt den Bytecode aus |
| **Garbage Collector** | Gibt nicht mehr benötigte Objekte frei |
| **Autoboxing** | Automatische Umwandlung `int` ↔ `Integer` |
| **Annotation** | Metadaten wie `@Override`, `@FunctionalInterface` |
| **Listener** | Objekt, dessen Methoden bei einem Ereignis aufgerufen werden |
| **Event** | Ereignisobjekt (`KeyEvent`, `MouseEvent`) mit Details zum Auslöser |
| **Callback** | Methode, die das Framework statt des eigenen Codes aufruft |
| **Dynamische Bindung** | Zur Laufzeit wird die Methode des tatsächlichen Objekttyps gewählt |
| **`enum`** | Aufzählungstyp: Klasse mit fester Menge benannter Objekte (`LINIE`, `JANUAR`, …); darf Attribute, Konstruktor und Methoden haben |
| **`values()` / `valueOf()`** | Alle Werte eines `enum` als Array / Wert zu einem Namen |
| **`ordinal()`** | Position eines `enum`-Wertes in der Deklaration, beginnend bei 0 |
| **switch-Ausdruck** | `switch`, das einen Wert liefert (`return switch (...) { case A -> ...; };`) |
| **`ActionListener`** | Listener für „Aktion ausgelöst" (Menüeintrag, Button) mit der Methode `actionPerformed` |
| **`MenuBar` / `Menu` / `MenuItem`** | Menüleiste, Menü und Eintrag in AWT |
| **`static import`** | Import statischer Elemente ohne Klassenname |
| **Stacktrace** | Ausgabe der Aufrufkette zum Zeitpunkt einer Exception |

---

*Lizenz: siehe [LICENSE](LICENSE).*
