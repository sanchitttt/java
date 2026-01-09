/*
    1) The abstract keyword can be applied to classes and methods.
    2) An abstract method has no body and must be implemented by subclasses.
    3) If a class contains at least one abstract method, the class must be declared abstract.
    4) An abstract class cannot be instantiated.
    5) An abstract class can have both abstract and non-abstract methods.
*/
abstract class Animal {

    // Abstract method (no implementation)
    abstract void sound();

    // Concrete method
    void sleep() {
        System.out.println("Animal sleeps");
    }
}

class Dog extends Animal {

    // Mandatory implementation
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class AbstractKeyword {

    public static void main(String[] args) {

        // Animal a = new Animal(); // ❌ cannot instantiate abstract class

        Animal a = new Dog(); // ✔ upcasting
        a.sound();            // Dog barks
        a.sleep();            // Animal sleeps
    }
}
