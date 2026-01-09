/*
    1) Java has two types of data types ie Primitive and Reference
    2) Primitive types include:
        i) byte - 1 byte
        ii) short - 2 bytes
        iii) int - 4 bytes
        iv) long - 8 bytes
        v) float - 4 bytes
        vi) double - 8 bytes
    3) Reference types include:
        i) String
        ii) Arrays
        iii) Classes
        iv) Objects
        v) Interfaces
        vi) Enums
    4) Primitive data types store the values directly, whereas non-primitive data types store reference to objects.
    5) Primitive data types have a fixed size and are usually stored in the stack memory and are accessed faster, whereas reference data types store the address instead of the value and the reference variable is stored in the stack memory whereas the actual object is stored in the heap memory.
    6) Each primitive has a Wrapper class
        i) int -> Integer
        ii) char -> Character
        iii) double -> Double
        iv) boolean -> Boolean
        v) byte -> Byte
        vi) short -> Short
        6.1) These wrapper classes are used when:
            i) When we use collections - Collections work with objects only
            ii) Utitility/helper methods - For parsing int or converting to string etc
            iii) For allowing null values
            iv) Exposes constants such as MAX_VALUE, MIN_VALUE
    
    7) Some other keypoints:
        i) String is non primitive
        ii) Arrays are also objects in Java

*/

public class VariablesAndDataTypes {

  // int variable
  // Note: We can separate numbers using _ for viewing purposes
  int num1 = 9;
  int num4 = 10_00_000;

  // byte variable
  byte by = 127;

  // short variable
  short sh = 558;

  // long variable (note: necessary to add appending L or l)
  long l = 5854l; 

  // float variable (note: necessary to add appending f or F)
  float f = 5.8f;
  // double variable
  double d = 5.8;

  // char variable
  char c = 'k';

  // boolean variable
  boolean b = true;

  // int variable with binary representation (litreals)
  int num2 = 0b101;

  // int variable with hexadecimal representation (litreals)
  int num3 = 0x8E;

  // int variable with hexadecimal representation (litreals)
  double d2 = 12e10;

  public static void main(String args[]) {}
}
