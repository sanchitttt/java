/*
  1) Java is a high level, multi-threaded, portable, strongly statically typed, JIT compiled programming language.
  2) Comes in Standard Edition, Enterprise Edition, Micro Edition and Java Smart Card
  3) Has a garbage collector
  
  1) Classname should be same as filename
  2) We can have multiple classes in the same file however there should be only one public class (You can have inner classes as well)
  3) Each class which we want to run or execute must have a main method (And thus library/utility classes never have a main function because they are not executed directly). In other words if the class is the entry point of execution then only it should have a main method
  
  Executing Java programs through CLI:
  1) Syntax: javac fileName - This creates a byte code version of your code with a .class extension. This .class file is machine/platform independent and can run on any OS as long it has the necessary tools (JVM < JRE < JDK)
  2) Syntax: java fileName - This executes a particular Java file
  
  Version Check:
  1) javac --version
*/
public class Intro {

  /*
  The below line is a standard line for all Java applications as a entrypoint.
  */
  public static void main(String args[]) {}
}
