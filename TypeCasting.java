/*
    1) Typecasting basically refers to converting a data type into another
    2) It can occur implicity by the compiler or explicity by the developer.
    3) We can convert a smaller data type into larger normally but converting a larger data type into a smaller leads to truncation.
        3.1) For ex: 
        int a = 10000;
        byte k = (byte) a;
        
        Since range of byte is -128 to 127 and the value is 10000.
        10000 % 256 = 16 is the value of k
        
        Thus data is lost.
        
        Note: That this modulo rule applies to integers only.
        
        3.2) In case of double/float -> int - Fractional part is discarded
    
    
*/

public class TypeCasting {

  public static void main(String args[]) {
    int a = 10000;

    byte k = (byte) a;
    
    System.out.print("k: ");
    System.out.println(k);
  }
}
