/*
    1) Exception Handling is concerned with handling exceptions/errors. These errors can be broadly classified into:
        i) Compile Time Errors
        ii) Runtime Errors
        iii) Logical Errors
        
    2) Hiearchy:    
        Object
    └── Throwable
        ├── Exception
        │    ├── RuntimeException
        │    │     └── ArithmeticException
        │    └── IOException (checked)
        └── Error

*/

class CustomException extends Exception {

  CustomException(String s) {
    System.out.println(s);
  }
}

public class ExceptionHandling {

  public static void main(String[] args) {
    int i = 4;
    int j = 0;

    try {
      if (j == 0) {
        throw new CustomException("Denominator shouldn't be zero");
      }
      j = i / j;
    } catch (ArrayIndexOutOfBoundsException outOfBoundsException) {
      System.out.println("Array out of bounds!");
    } catch (Exception e) {
      System.out.println("Something went wrong!");
    }
  }
}
