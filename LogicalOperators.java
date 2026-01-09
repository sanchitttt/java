public class LogicalOperators {

    public static void main(String[] args) {

        boolean a = true;
        boolean b = false;

        // Logical AND
        System.out.println(a && b);  // false (both must be true)

        // Logical OR
        System.out.println(a || b);  // true (at least one true)

        // Logical NOT
        System.out.println(!a);      // false

        // Logical XOR (true if exactly one operand is true)
        System.out.println(a ^ b);   // true

        // Short-circuit AND
        int x = 5;
        System.out.println(false && (++x > 10)); // false, x not incremented
        System.out.println(x);                   // 5

        // Non short-circuit AND
        System.out.println(false & (++x > 10));  // false, but x incremented
        System.out.println(x);                   // 6

        // Short-circuit OR
        int y = 10;
        System.out.println(true || (++y > 20));  // true, y not incremented
        System.out.println(y);                   // 10

        // Non short-circuit OR
        System.out.println(true | (++y > 20));   // true, y incremented
        System.out.println(y);                   // 11
    }
}
