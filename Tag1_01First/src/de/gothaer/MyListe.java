package de.gothaer;

public interface MyListe {

    boolean moveNext();
    boolean movePrev();
    boolean empty();
    default boolean moveLast(){
        if(empty()) return false;
        while(moveNext()){}
        return true;
    }
}
