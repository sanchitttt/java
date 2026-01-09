/*
    1) An interface is a blueprint that defines a contract of methods
    that a class must implement.

    2) One can inherit/extend interface, similar to classes.
    
    3) It specifies WHAT a class should do, not HOW it should do it.
    
    4) Interfaces can be classified into three types:
      i) Normal Interface
        - May contain multiple abstract methods
        - Can also contain default and static methods
        - Can contain constants (public static final variables)

      ii) Functional Interface (SAM)
        - Contains exactly one abstract method
        - Can have default, static, and Object class methods
        - Used with lambda expressions

      iii) Marker Interface
        - Does not contain any methods
        - Used to mark a class for special behavior
*/

interface Animal {
  // implicitly public, static, final
  int LEGS = 4;

  // implicitly public and abstract
  void sound();
}

interface Monkey extends Animal {}

class Dog implements Animal {

  @Override
  public void sound() {
    System.out.println("Dog barks");
  }
}

public class Interfaces {

  public static void main(String[] args) {
    Animal a = new Dog(); // interface reference
    a.sound(); // Dog barks
    System.out.println(Animal.LEGS); // 4
  }
}
