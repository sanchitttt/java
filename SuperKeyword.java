/*
  1) super() is used to call the constructor of the parent class.
  2) If a constructor does not explicitly call super(), the compiler inserts a call to the no-arg constructor of the parent.
  3) Using super(args) explicitly calls a specific parent constructor.
  4) Every class in Java implicitly extends java.lang.Object.
  5) this() is used to call another constructor of the same class.
  6) super() or this() must be the first statement in a constructor.
*/


class A {

  public A() {
    System.out.println("Inside A");
  }

  public A(int x) {
    System.out.println("Inside A int");
  }
}

class B extends A{

  public B() {
    super(5);
    System.out.println("Inside B");
  }

  public B(int x) {
    System.out.println("Inside B int ");
  }
}

public class SuperKeyword {
    public static void main(String args[]) {
      B b = new B();
      
      
    }
}
