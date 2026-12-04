package container;

public class Stapel<HERBERT> {

    private static final int DEFAULT_SIZE = 10;

    private int index;
    private HERBERT[] values;

    public Stapel() throws StapelException {
       this(DEFAULT_SIZE);
    }

    public Stapel(int size) throws StapelException {

        try {
            values =(HERBERT []) new Object[size];
            index = 0;
        } catch (Exception e) {
            throw new StapelException("Init", e);
        }
    }
    public void push(HERBERT value) throws StapelException{

        try {
            // Erst schreiben, DANN erhoehen: Schlaegt das Schreiben fehl,
            // bleibt index unveraendert und der Stapel in einem gueltigen Zustand.
            // (Bei values[index++] = value wuerde index schon VOR der
            // Bereichspruefung erhoeht.)
            values[index] = value;
            index++;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new StapelException("Overflow",e);
        }
    }
    public HERBERT pop() throws StapelException{
        if( isEmpty()) throw new StapelException("Underflow");
        return values[--index];
    }

    public boolean isEmpty() { return index == 0; }
    public boolean isFull() { return index == values.length; }
}
