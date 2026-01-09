/*
    1) Enums are used to represent a fixed set of named constants.
    2) They provide:
    i) Type safety
    ii) Better readability
    3) Internally, enums are implemented as final classes and can have:
    i) Instance fields
    ii) Methods
    iii) Constructors (implicitly private)
    4) Enums cannot be inherited (cannot extend other classes).
    5) Enums can implement interfaces and override methods.
*/

enum Status {
  SUCCESS(200, "OK", true),
  ERROR(500, "Internal Server Error", false),
  PENDING(102, "Processing", false);

  private final int code;
  private final String message;
  private final boolean retryable;

  // Constructor
  Status(int code, String message, boolean retryable) {
    this.code = code;
    this.message = message;
    this.retryable = retryable;
  }

  // Getters
  public int getCode() {
    return code;
  }

  public String getMessage() {
    return message;
  }

  public boolean isRetryable() {
    return retryable;
  }
}

public class Enums {

  public static void main(String[] args) {
    Status s = Status.ERROR;
    System.out.println(s.getCode()); // 500
    System.out.println(s.getMessage()); // Internal Server Error
    System.out.println(s.isRetryable()); // false
  }
}
