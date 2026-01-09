/*
    1) Ducking exceptions is simply not handling the exception in the current method and passing it to the caller.
    2) Uses the "throws" keyword for letting a function which is invoking the function which will throw an error to handle it

*/

import java.io.IOException;

class A {

  void method1() throws IOException {
    throw new IOException("IO failure");
  }

  void method2() throws IOException {
    method1(); // exception is propagated
  }
}

public class DuckingExceptions {

  public static void main(String[] args) {
    A obj = new A();

    try {
      obj.method2(); // handled here
    } catch (IOException e) {
      System.out.println("Exception handled in main");
    }
  }
}
