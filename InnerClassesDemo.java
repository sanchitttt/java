/*
    An inner class is a class declared inside another class or interface.
    It is used to logically group classes and to access members of the outer class.
    
    There can be four types of inner classes:
    1) Non static inner class
    2) Static nested class
    3) Local inner class (inside a method)
    4) Anonymous inner class
    5) Abstract inner class
*/

class Outer {

  abstract class Inner {

    abstract void display();
  }

  class ChildInner extends Inner {

    @Override
    void display() {
      System.out.println("Implemented in ChildInner");
    }
  }
}

public class InnerClassesDemo {

  int x = 10;

  // 1) Member (non-static) Inner Class
  class MemberInner {

    void show() {
      System.out.println("Member Inner Class: x = " + x);
    }
  }

  // 2)  Static Nested Class
  static class StaticNested {

    void show() {
      System.out.println("Static Nested Class");
    }
  }

  void methodWithLocalClass() {
    int y = 20;

    // 3) Local Inner Class (inside a method)
    class LocalInner {

      void show() {
        System.out.println("Local Inner Class: y = " + y);
      }
    }

    LocalInner li = new LocalInner();
    li.show();
  }

  public static void main(String[] args) {
    InnerClassesDemo outer = new InnerClassesDemo();

    // Using Member Inner Class
    InnerClassesDemo.MemberInner mi = outer.new MemberInner();
    mi.show();

    // Using Static Nested Class
    InnerClassesDemo.StaticNested sn = new InnerClassesDemo.StaticNested();
    sn.show();

    // Using Local Inner Class
    outer.methodWithLocalClass();

    // 4) Anonymous Inner Class - todo
    Runnable r = new Runnable() {
      @Override
      public void run() {
        System.out.println("Anonymous Inner Class");
      }
    };

    r.run();

    Outer outer2 = new Outer();
    Outer.ChildInner obj = outer2.new ChildInner();
    obj.display();
  }
}
