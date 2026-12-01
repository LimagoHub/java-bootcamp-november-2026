package de.gothaer;

public interface MyListe {

    boolean moveNext();
    boolean movePrev();
    boolean empyt();
    default boolean moveLast(){
        if(empyt()) return false;
        while(moveNext()){}
        return true;
    }
}
