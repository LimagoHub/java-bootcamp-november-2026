package application;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        int [] values = { 31,75,92,4,53};

        //int [] ohneDasErste = Arrays.copyOfRange(values,1, values.length);

        /*
        for (int i = 0; i < ohneDasErste.length; i++) {
            System.out.println(ohneDasErste[i]);
        */
        System.out.printf("Groesster Wert ist %d. ", max(values));
    }

    int max(int [] data) {
        if(data.length == 0) return Integer.MIN_VALUE;
        int ersterWert = data[0];
        int maxOfRest = max(Arrays.copyOfRange(data,1, data.length));
        return ersterWert > maxOfRest ? ersterWert : maxOfRest;
    }
}
