/*
    1) Polymorphism is an OOP concept that allows an object to take multiple forms.
    2) The word polymorphism is derived from:
    - Poly: many
    - Morph: forms
    3) Polymorphism can be:
    - Compile-time (method overloading)
    - Run-time (method overriding)
*/

class Calculator {
    
    // Method overloading below (Compile time polymorphism)
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}


class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

public class Polymorphism {

    
    public static void main(String[] args) {
        
        /*
            The behavior below is also called Dynamic Method Dispatch because the actual method
             which is executed is decided at runtime based on the actual object and not the 
             type.
        */
        Animal a = new Dog();  // parent reference, child object
        a.sound();             // Dog's sound()
    }
}

