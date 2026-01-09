public class DefaultVsParametrizedConstructor {

    int x;
    int y;

    // 1️⃣ Default constructor (no parameters)
    DefaultVsParametrizedConstructor() {
        x = 0;
        y = 0;
        System.out.println("Default constructor called");
    }

    // 2️⃣ Parameterized constructor
    DefaultVsParametrizedConstructor(int x, int y) {
        this.x = x;
        this.y = y;
        System.out.println("Parameterized constructor called");
    }

    void display() {
        System.out.println("x = " + x + ", y = " + y);
    }

    public static void main(String[] args) {

        // Calls default constructor
        DefaultVsParametrizedConstructor obj1 =
                new DefaultVsParametrizedConstructor();
        obj1.display();

        // Calls parameterized constructor
        DefaultVsParametrizedConstructor obj2 =
                new DefaultVsParametrizedConstructor(10, 20);
        obj2.display();
    }
}
