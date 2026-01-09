/*
    1) A constructor is a special method that has the same name as the class. It is automatically called when an object is created. It is used to initialize the state of the object.
    2) Constructors do not have a return type (not even void).
    3) A class can have multiple constructors (constructor overloading).
    4) If no constructor is defined, Java provides a default constructor.
    5) Changing the access modifier of the constructor changes the behavior how an object can be created from a class.
        i) public constructor - zero restriction, object can be created from anywhere
        ii) default (no modifier) - same package only
        iii) protected constructor - classes which inherit the class + same package
        iv) private constructor - no external object creation, ie object creation controlled inside the class
        
        Each access modifier can relate to a design pattern:
        i) public - Normal POJOs
        ii) default - Package level control
        iii) protected - Framework Inheritance
        iv) private - Singelton/ Utility
*/

// Public constructor
class PublicCar {

    public PublicCar() {
        System.out.println("Public constructor");
    }
}

// default constructor — same package only
class DefaultBike {

    DefaultBike() {
        System.out.println("Default constructor");
    }
}

// protected constructor — inheritance or same package
class Animal {

    protected Animal() {
        System.out.println("Animal constructor");
    }
}

class Dog extends Animal {

    public Dog() {
        super();   // ✅ allowed (subclass)
    }
}

// private constructor — no external object creation
class Utility {

    private Utility() {
        System.out.println("Private constructor");
    }

    public static void doSomething() {
        System.out.println("Utility method");
    }
}

// private constructor - singleton
class Singleton {

    private static Singleton instance;

    private Singleton() { }

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}



public class Constructor {
    
}
