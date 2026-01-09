/*
1) Inheritance is an OOP concept where a child class acquires the fields and
   methods of a parent class using the 'extends' keyword.
2) Java allows a class to inherit only one class to avoid ambiguity
   (diamond problem). Multiple inheritance is supported using interfaces however.
3) Method overriding occurs when a child class provides its own implementation
   of a method already defined in the parent class.
*/

class Animal {

  String type = "Animal";

  public void sound() {
    System.out.println("Animal makes a sound");
  }
}

class Dog extends Animal {

  String breed = "Labrador";

  // Method overriding
  @Override
  public void sound() {
    System.out.println("Dog barks");
  }
}

public class Inheritance {

  public static void main(String[] args) {
    Dog dog = new Dog();

    // Inherited field
    System.out.println(dog.type); // Animal

    // Child-specific field
    System.out.println(dog.breed); // Labrador

    // Overridden method
    dog.sound(); // Dog barks
  }
}
