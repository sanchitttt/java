/*
    In Java, methods are nothing but functions itself.

    Method overloading allows one to define the same function ie with the same function name 
    multiple times given that the parameters are different (The difference could be in 
    different number of parameters, different data types of parameters, or different order 
    of parameter types)

    At the time of invocation the method with matching parameters is automatically picked
*/

class Calculator {

  public int add(int x, int y) {
    return x + y;
  }

  public double add(double x, double y) {
    return x + y;
  }

  public double add(long x, long y) {
    return x + y;
  }
}

public class MethodOverloading {

  // Example method
  public void sayHello() {
    System.out.println("Hello World");
  }

  public static void main(String args[]) {
    Calculator calculator = new Calculator();

    calculator.add(1l, 2l);
    calculator.add(1, 2);

    double d1 = 2.4;
    double d2 = 2.6;

    calculator.add(d1, d2);
  }
}
