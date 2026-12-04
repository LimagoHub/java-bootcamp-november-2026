package collection;

import java.util.Optional;

public class ListeImpl implements Liste{


    private Kettenglied start;
    private Kettenglied akt;

    public ListeImpl() {
        start = akt = null;
    }

    @Override
    public void append(final Object value) {
        Kettenglied neu = new Kettenglied(value);
        if(isEmpty()) {
            start = neu;
        } else {
            moveLast();
            akt.nach = neu;
            neu.vor = akt;
        }
        akt = neu;
    }

    @Override
    public boolean remove() {
        return false;
    }

    @Override
    public Optional<Object> get() {
        if(isEmpty()) return Optional.empty();
        return Optional.empty();
    }

    @Override
    public boolean update(final Object value) {
        return false;
    }

    @Override
    public boolean movePrevious() {
        return false;
    }

    @Override
    public boolean moveNext() {
        return false;
    }

    @Override
    public boolean moveFirst() {
        return false;
    }

    @Override
    public boolean moveLast() {
        return false;
    }

    @Override
    public boolean isEmpty() {
        return start == null;
    }

    @Override
    public boolean isBol() {
        return start == akt;
    }

    @Override
    public boolean isEol() {
        return isEmpty() || akt.nach==null;
    }

    private class Kettenglied {
        Kettenglied vor;
        Kettenglied nach;
        Object data;

        public Kettenglied(final Object data) {
            this.data = data;
            vor = nach = null;
        }
    }

}
