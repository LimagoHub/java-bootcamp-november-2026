package collection;

import java.util.Optional;

/**

    Eine alternative Liste
 */
public interface Liste {

    /**
     * Haengt value hinten an die Liste an. Danach steht der Cursor auf dem neuen Element.
     *
     * @param value  das neue Objekt
     */
    void append(Object value);

    /**
     * Loescht das Element an der aktuellen Position. Danach steht der Cursor auf dem
     * Nachfolger (bzw. auf dem neuen letzten Element, wenn das letzte geloescht wurde).
     *
     * @return true, wenn der Datensatz erfolgreich geloescht wurde, false bei leerer Liste
     */
    boolean remove();

    Optional<Object> get();

    /**
     * ersetzt das aktuelle Objekt durch value
     * @param value  neues Objekt
     * @return erfolg oder misserfolg
     */
    boolean update(Object value);

    default void clean(){
        while(remove());

    }

    boolean movePrevious() ;

    boolean moveNext() ;

    default boolean moveFirst() {
        if (isEmpty()) return false;
        while(movePrevious());
        return true;
    }


    default boolean moveLast() {
        if (isEmpty()) return false;
        while(moveNext());
        return true;
    }

    boolean isEmpty();


    /**
     *
     * @return true, wenn die liste entweder leer ist oder der Cursor auf dem
     * ersten satz steht
     */
    boolean isBol();

    /**
     *
     * @return true, wenn die Liste entweder leer ist oder der Cursor auf dem
     * letzten Satz steht
     */
    boolean isEol();
}
