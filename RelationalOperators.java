public class RelationalOperators{

    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        // Equality operators
        System.out.println(a == b);   // false (10 is not equal to 20)
        System.out.println(a != b);   // true  (10 is not equal to 20)

        // Comparison operators
        System.out.println(a > b);    // false
        System.out.println(a < b);    // true
        System.out.println(a >= 10);  // true
        System.out.println(b <= 15);  // false

        // Works with byte, short, char (promoted to int internally)
        byte x = 5;
        short y = 5;
        System.out.println(x == y);   // true

        char c1 = 'A';   // ASCII 65
        char c2 = 'B';   // ASCII 66
        System.out.println(c1 < c2);  // true

        // Floating-point comparison
        double d1 = 0.1 + 0.2;
        double d2 = 0.3;
        System.out.println(d1 == d2); // false (precision issue)

        // Reference comparison (IMPORTANT)
        String s1 = new String("Java");
        String s2 = new String("Java");
        System.out.println(s1 == s2);     // false (different objects)
        System.out.println(s1.equals(s2)); // true (same content)
    }
}
