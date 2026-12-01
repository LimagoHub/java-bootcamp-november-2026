package container;

public class Stapel {

    private static final int DEFAULT_SIZE = 10;

    private int index;
    private int[] values;

    public Stapel() {
       this(DEFAULT_SIZE);
    }

    public Stapel(int size) {
        values = new int[size<1?DEFAULT_SIZE:size];
        index = 0;
    }
    public void push(int value) {
        if(isFull()) return;
        values[index++] = value;
    }
    public int pop() {
        if( isEmpty()) return 0;
        return values[--index];
    }

    public boolean isEmpty() { return index == 0; }
    public boolean isFull() { return index == values.length; }
}
