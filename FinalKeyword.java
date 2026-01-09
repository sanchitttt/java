/*
    1) Final keyword can be applied to a variable, method or class.
        Variable - Value cannot be re-assigned.
        Method - Cannot be overriden
        Constructor - ?
        Class - Cannot be inherited
    

*/

class A {
    final int x = 10;

    void test() {
        // x = 20; // ❌ compile-time error
    }
}

class Parent {
    final void show() {
        System.out.println("Final method");
    }
}

class Child extends Parent {
    // void show() { }  // ❌ cannot override
}


final class Utility {
    static void help() {}
}

// class Test extends Utility {}  // ❌ not allowed


public class FinalKeyword {
    
}
