import java.util.Scanner;

class PlateStack {

  private int[] arr;
  private int size = 0;
  private int top = 0;

  PlateStack(int size) {
    this.size = size;
    arr = new int[size];
    top = -1;
  }

  // Push
  public void push(int element) {
    if (top == size - 1) {
      return;
    }

    arr[++top] = element;
  }

  // Pop
  public int pop() {
    if (top < 0) {
      System.out.println("No elements exists");
      return -1;
    }

    return arr[top--];
  }

  // Peek
  public int peek() {
    if (top == -1) return -1;
    return arr[top];
  }

  public int noOfPlatesTaken() {
    return this.size - this.top - 1;
  }

  // Print
  public void print() {
    for (int i = 0; i <= top; i++) {
      System.out.print(this.arr[i] + " ");
    }
  }
}

public class Driver {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    
    System.out.print("Enter number of plates: ");
    int noOfPlates1 = sc.nextInt();
    PlateStack stack1 = new PlateStack(noOfPlates1);

    System.out.println("Enter plate values:");
    for (int i = 0; i < noOfPlates1; i++) {
      int val = sc.nextInt();
      stack1.push(val);
    }

    
    System.out.print("Enter number of plates: ");
    int noOfPlates2 = sc.nextInt();
    PlateStack stack2 = new PlateStack(noOfPlates2);

    System.out.println("Enter plate values:");
    for (int i = 0; i < noOfPlates2; i++) {
      int val = sc.nextInt();
      stack2.push(val);
    }

    while (true) {
      System.out.println("\n==== MENU ====");
      System.out.println("1. Push to Stack 1");
      System.out.println("2. Pop from Stack 1");
      System.out.println("3. No of plates taken from Stack 1");
      System.out.println("4. Push to Stack 2");
      System.out.println("5. Pop from Stack 2");
      System.out.println("6. No of plates taken from Stack 2");
      System.out.println("7. Exit");
      System.out.print("Enter choice: ");

      int choice = sc.nextInt();

      switch (choice) {
        case 1:
          System.out.print("Enter value: ");
          stack1.push(sc.nextInt());
          break;
        case 2:
          System.out.println("Popped from Stack 1: " + stack1.pop());
          break;
        case 3:
          System.out.println(
            "No of plates taken from stack 1 => " + stack1.noOfPlatesTaken()
          );
          break;
        case 4:
          System.out.print("Enter value: ");
          stack2.push(sc.nextInt());
          break;
        case 5:
          System.out.println("Popped from Stack 2: " + stack2.pop());
          break;
        case 6:
          System.out.println(
            "No of plates taken from stack 2 => " + stack2.noOfPlatesTaken()
          );
          break;
        case 7:
          sc.close();
          break;
        default:
          System.out.println("Invalid choice!");
      }
    }
  }
}
