/*
    this keyword is a reference variable that refers to the current object of the class.

*/

class Student {

  int id;
  String name;

  // Constructor using 'this' to distinguish instance variables
  Student(int id, String name) {
    this.id = id; // this.id → instance variable
    this.name = name; // this.name → instance variable
  }

  // Method using 'this' to call another method
  void display() {
    this.print(); // optional but explicit
  }

  void print() {
    System.out.println("Id: " + id + ", Name: " + name);
  }
}

public class ThisKeywordExample {

  public static void main(String[] args) {
    // Creating an object
    Student s = new Student(1, "Alice");

    // Calling method
    s.display();
  }
}
