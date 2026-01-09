/*
    1) Encapsulation is one of the pillars of OOPS that combines/bundles data and the functions that work on that data
    into a single unit, like a class. This protective layer around the data maintains its integrity and prevents unauthorized access.

    2) In otherwords encapsulation is involved with hiding internal components and data and are accessed through controlled interfaces only.
    
    3) To achieve encapsulation, one can typically do it in the following ways:
        i) Declare data members as private. This restricts direct access to the data from outside the class.
        ii) Provide public methods (getters and setters): These methods are used instead for accessing values or updating them. Thus data and user validation logic can be written inside these methods.
    
*/
class BankAccount {

  private double balance;

  public BankAccount(double initialBalance) {
    setBalance(initialBalance); // reuse validation
  }

  // PRIVATE setter (internal use only)
  private void setBalance(double balance) {
    if (balance < 0) {
      throw new IllegalArgumentException("Balance cannot be negative");
    }
    this.balance = balance;
  }

  // Behavior-based methods
  public void deposit(double amount) {
    if (amount <= 0) return;
    setBalance(this.balance + amount);
  }

  public void withdraw(double amount) {
    if (amount <= 0 || amount > balance) return;
    setBalance(this.balance - amount);
  }

  // Read-only access
  public double getBalance() {
    return balance;
  }
}

public class Encapsulation {

  public static void main(String[] args) {
    BankAccount account = new BankAccount(1000);

    // account.balance = 5000;   // ❌ Not allowed (private)

    account.deposit(500);
    account.withdraw(200);

    System.out.println("Balance: " + account.getBalance());
  }
}
