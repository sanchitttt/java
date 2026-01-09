/*
    1) A functional interface or SAM (Single Abstract Method) is an interface that contains exactly one abstract method.
    2) It can be implemented using an anonymous class or a lambda expression.
    3) It may contain default, static access modifiers and Object class methods.
*/

@FunctionalInterface
interface Debug {
  void trace();

  static void log() {
    System.out.println("Logging");
  }
}

public class FunctionalInterfaceDemo {

  public static void main(String[] args) {
    // Method 1: Anonymous class
    Debug debug = new Debug() {
      public void trace() {
        System.out.println("Tracing debug point");
      }
    };

    debug.trace();
    // Method 2: Lambda Functions
    Debug debug2 = () -> System.out.println("Tracing debug point");
  }
}
