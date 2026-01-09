/*
    Anonymous Object is nothing but like when we create an instance/object of a class
    without storing it and directly using it
*/

class Student {

  String name;
  int age;

  Student(String name, int age) {
    this.name = name;
    this.age = age;
  }

  public void sayHi() {
    System.out.println("hi");
  }
}

public class AnonymousObject {

  public static void main(String args[]) {
    new Student("Sanchit", 23).sayHi(); // Anoymous Object
  }
}
