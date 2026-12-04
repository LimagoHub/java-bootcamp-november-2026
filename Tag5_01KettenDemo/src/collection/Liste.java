package collection;

import java.util.Optional;

/**

    Eine alternative Liste
 */
public interface Liste {

    /**
     *
     * @param value
     */
    void append(Object value);

    /**
     * LOescht das Element an der aktuellen Oositio
     *
     * @return true, wenn der datensatz erfolgreich geloescht wurde, false bei leerer Liste
     */
    boolean remove();

    Optional<Object> get();

    /**
     * ersetzt das aktuelle Objekt durch value
     * @param value  neues Objekt
     * @return erfolg oder misserfolg
     */
    boolean update(Object value);

    boolean movePrevious() ;

    boolean moveNext() ;

    boolean moveFirst();

    boolean moveLast();

    boolean isEmpty();


    /**
     *
     * @return true, wenn die liste entweder leer ist oder der Cursor auf dem
     * ersten satz steht
     */
    boolean isBol();

    /**
     *
     * @return true, wenn die liste entweder leer ist oder der Cursor auf dem
     * ersten satz steht
     */
    boolean isEol();
}
