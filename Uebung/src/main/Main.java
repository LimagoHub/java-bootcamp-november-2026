package main;

public class Main {
    public static void main(String[] args) {
        new B();
        new B();
    }
}
class A {
    static{
        System.out.println("A");
    }
    {
        System.out.println("D");
    }


    public A() {
        System.out.println("B");
        foo();
    }
    public void foo() {
        System.out.println("Hier ist Foo von a");
    }
}
class B extends A {
    public B() {
        System.out.println("C");
   }

    public void foo() {
        System.out.println("Hier ist Foo von b");
    }
}
