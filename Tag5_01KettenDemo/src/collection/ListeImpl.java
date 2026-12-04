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
        if(isEmpty()) return  false;

        if(isBol() && isEol() ){
            start = akt = null;
            return true;
        }

        if(isBol()) {
            moveNext();
            start = akt;
            start.vor = null;
            return true;
        }
        if(isEol()) {
            movePrevious();
            akt.nach = null;
            return true;
        }
        akt.vor.nach = akt.nach;
        akt.nach.vor = akt.vor;
        moveNext();

        return true;
    }

    @Override
    public Optional<Object> get() {
        if(isEmpty()) return Optional.empty();
        return Optional.of(akt.data);
    }

    public void clean() {
        start = akt = null;
    }

    @Override
    public boolean update(final Object value) {
        if(isEmpty()) return false;
        akt.data = value;
        return true;
    }

    @Override
    public boolean movePrevious() {
        if(isBol()) return false;
        akt = akt.vor;
        return true;
    }

    @Override
    public boolean moveNext() {
        if(isEol()) return false;
        akt = akt.nach;
        return true;
    }

    @Override
    public boolean moveFirst() {
        if(isEmpty()) return false;
        akt = start;
        return true;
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
