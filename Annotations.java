/*
    1) Annotations are metadata that provide information about the code.
    2) They do not change program logic
    3) They are used by
        i) the compiler
            @Override: Ensures a method is actually overriding, Prevents a small potiential bugs
        ii) build tools
             @SuppressWarnings("unchecked") - Used by IDEs, static analyzers, build tools
        iii) runtime frameworks
            @Entity
            @Service
            @Autowired
             Used heavily in frameworks like Spring, Hibernate, JPA
    4) Common built-in annotations:
        @Override           // compile-time check
        @Deprecated         // marks code as obsolete
        @SuppressWarnings   // suppress compiler warnings
        @FunctionalInterface // enforces single abstract method

*/
class Parent {
    void show() {}
}

class Child extends Parent {

    @Override
    void show() {
        System.out.println("Overridden method");
    }
}


public class Annotations {
    
}
