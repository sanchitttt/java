/*
    There are multiple ways of taking input in Java:

    1) System.in.read()
    - Reads a single character from input
    - Returns the ASCII value of the character
    - Can read only one byte at a time
    - Not suitable for reading numbers or strings directly

    2) BufferedReader
    - Used to read text input efficiently
    - Reads entire lines using readLine()
    - Requires InputStreamReader to convert byte stream to character stream
    - Faster than Scanner
    - Needs exception handling (IOException)
    - Input must be manually parsed (Integer.parseInt, etc.)

    3) Scanner
    - Provides built-in methods like nextInt(), nextLine(), nextDouble()
    - Easier to use and more readable
    - Slower than BufferedReader due to regex parsing
    - Suitable for small programs and beginners
*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class TakingInputs {

  public static void main(String a[]) throws IOException {
    // System.out.println("Enter a number");

    // int num = System.in.read();

    // System.out.println(num);

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    System.out.println("Enter a number:");
    int num2 = Integer.parseInt(br.readLine());

    System.out.println("Enter your name:");
    String name = br.readLine();

    System.out.println("Number: " + num2);
    System.out.println("Name: " + name);
    
    br.close();
    
    Scanner sc = new Scanner(System.in);
    
    int num = sc.nextInt();
    String s = sc.nextLine();
    
  }
}
