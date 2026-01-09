/*
1) Java is an object-oriented programming language.
2) Most real-world entities can be represented as objects in Java.
   Each object has:
      i) Properties (state / variables)
      ii) Behaviors (methods)
3) A class is a blueprint used to create multiple objects (instances).
*/

class Calculator {

    // Behavior (method)
    public int add(int x, int y) {
        return x + y;
    }
}

public class ClassAndObjects {

    public static void main(String[] args) {

        // Creating an object of Calculator class
        Calculator calculator = new Calculator();

        // Calling method using object
        int result = calculator.add(3, 4);

        // Printing the result
        System.out.println("Sum = " + result);
    }
}