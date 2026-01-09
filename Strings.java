/*
    1) Strings are non primitive data type created using double quotes.
    
    2) Java maintains a String constant pool where all possible set of strings used in the program are stored.
    These strings are garbage collected automatically when not required.
        For example:
        
        String name = "Sanchit";
        
        name = name + " Tewari";
        
        In the string pool both Sanchit, Tewari and Sanchit Tewari are stored and Sanchit & Tewari are later garbage collected.
        
        So all strings are immutable basically and whenever we change a string a new string is created and only the reference is changed.
        
    3) StringBuffers - StringBuffer is a mutable sequence of characters, Unlike String, its content can be modified without creating new objects.
    3.1) Some key properties: 
        i) Mutable
        ii) Thread safe
        iii) Slower than StringBuilder
        iv) Exposes a lot of useful methods for string manipulation and has a starting capacity of 16 characters. New capacity = (oldCapacity * 2) + 2
    
    
    
    
*/

public class Strings {

  public static void main(String[] args) {
    // Method 1: Creating String using 'new' keyword (allowed but NOT recommended - Uses extra memory since "Hello" → stored in String Constant Pool and new String("Hello") → creates a new object in heap)
    String myStr = new String("Hello");
    System.out.println(myStr);
    
    // Method 2: Recommended way of creating strings
    String myStr2 = "Hello World!";
    System.out.println(myStr2);
    
    StringBuffer sb = new StringBuffer("Sanchit");
    sb.append(" Tewari");
    
    
    System.out.println(sb);
  }
}
