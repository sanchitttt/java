/*
    1) Anonymous class are the classes which are created simply using the {} (curly braces) and have no name
    
    2) They are used when a function which is one time or is not reusable is required or a one time custom overriden implementation is required
    3) It could implement an interface or an abstract class
    4) It cannot have constructors or static members (except constants)

*/
interface Greeting {
  void sayHello();
}

abstract class Animal {

  abstract void sound();
}

public class AnonymousClass {

  public static void main(String[] args) {
    Greeting g = new Greeting() {
      @Override
      public void sayHello() {
        System.out.println("Hello from anonymous class");
      }
    };
    
    // Alternative way through lambda functions
    Greeting g2 = () -> System.out.println("Hello from anonymous class");

    g.sayHello();

    Animal a = new Animal() { // This anonymous class basically extends the Animal class and is thus a abstract anonymous class
      @Override
      void sound() {
        System.out.println("Dog barks");
      }
    };

    a.sound();
  }
}
