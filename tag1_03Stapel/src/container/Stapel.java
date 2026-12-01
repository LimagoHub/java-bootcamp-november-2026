package container;

public class Stapel<HERBERT> {

    private static final int DEFAULT_SIZE = 10;

    private int index;
    private HERBERT[] values;

    public Stapel() {
       this(DEFAULT_SIZE);
    }

    public Stapel(int size) {
        values =(HERBERT []) new Object[size<1?DEFAULT_SIZE:size];
        index = 0;
    }
    public void push(HERBERT value) throws StapelException{
        if(isFull()) throw new StapelException("Overflow");
        values[index++] = value;
    }
    public HERBERT pop() {
        if( isEmpty()) return null;
        return values[--index];
    }

    public boolean isEmpty() { return index == 0; }
    public boolean isFull() { return index == values.length; }
}
