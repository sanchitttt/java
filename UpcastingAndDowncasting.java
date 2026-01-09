/*
    1) Upcasting and downcasting are forms of reference type casting in Java.
    2) Upcasting is casting a child class reference to a parent class reference.
        - It happens implicitly.
    3) Downcasting is casting a parent class reference to a child class reference.
        - It requires explicit casting.
    4) Downcasting is checked at runtime and may throw ClassCastException.
*/

class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

public class UpcastingAndDowncasting {

    public static void main(String[] args) {

        // 🔼 Upcasting (implicit)
        Animal a = new Dog();   // child → parent
        a.sound();              // Dog's sound()

        // a.bark();            // ❌ not accessible via parent reference

        // 🔽 Downcasting (explicit)
        Dog d = (Dog) a;        // parent → child
        d.bark();               // now accessible
    }
}
