/*
In Java, any arithmetic operation involving byte, short, or char is first promoted to int, and then the operation is performed.
*/
public class AssignmentOperators {

    public static void main(String[] args) {

        // 1️⃣ Simple assignment
        int a = 10;              // assigns 10 to variable a

        // 2️⃣ Arithmetic compound assignment operators
        a += 5;                  // a = a + 5  → 15
        a -= 3;                  // a = a - 3  → 12
        a *= 2;                  // a = a * 2  → 24
        a /= 4;                  // a = a / 4  → 6
        a %= 4;                  // a = a % 4  → 2

        // 3️⃣ Bitwise assignment operators
        int b = 5;               // 5 = 0101
        b &= 3;                  // 0101 & 0011 → 0001 → 1
        b |= 8;                  // 0001 | 1000 → 1001 → 9
        b ^= 2;                  // 1001 ^ 0010 → 1011 → 11

        // 4️⃣ Shift assignment operators
        int c = 8;               // 8 = 1000
        c <<= 1;                 // left shift → 16
        c >>= 2;                 // right shift → 4

        // 5️⃣ Assignment operators return a value
        int x, y;
        x = y = 20;              // assigns 20 to y, then y to x

        // 6️⃣ IMPORTANT: implicit casting with compound assignment
        byte k = 10;
        k += 5;                  // ✅ allowed (implicit cast)
        // k = k + 5;            // ❌ compile-time error (int → byte)

        // 7️⃣ Assignment inside expressions
        int p = 5;
        int q = (p = 10);        // p becomes 10, q gets 10

        // Print results
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("x = " + x + ", y = " + y);
        System.out.println("k = " + k);
        System.out.println("p = " + p + ", q = " + q);
    }
}
