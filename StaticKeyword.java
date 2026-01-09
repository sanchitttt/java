/*
    1) The static keyword can be used across a variable, method or block.
    2) Static variable - The value is same across all objects and can be changed
    3) Static method - The function can be called without creating an instance of the class
    4) Static block - Called once before the constructor inside a class

*/

class Human {

  static int eyes = 2;
    
  static {
    System.out.println("Static block called!");
  }
  
  public Human(){
    System.out.println("Constructor Invoked");
  }
  
  public void getNoOfEyes() {
    System.out.println("No of eyes: " + eyes);
  }

  public static void staticFn() {
    System.out.println("This fn can be called without creating an instance");
  }
}

public class StaticKeyword {

  public static void main(String args[]) {
    Human human = new Human();

    Human.staticFn();
    int eyes = Human.eyes;

    Human.eyes = 4; // Changes for all instances

    System.out.println(Human.eyes);
  }
}
