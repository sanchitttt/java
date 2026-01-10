/*
    1) A thread is the smallest unit of execution that performs a specific task.
    2) Threads share the same process resources and execute concurrently.
    3) Threads can be created by:
    i) Extending the Thread class
    ii) Implementing the Runnable interface
    4) The Thread class internally implements the Runnable interface.
    5) The run() method contains the task to be executed.
    6) Calling start() creates a new thread and internally invokes run().
*/

class EmailService extends Thread {

  public void send() {
    try {
      for (int i = 0; i < 100; i++) {
        System.out.println("Sending mail " + (i + 1));
        Thread.sleep(10);
      }
    } catch (InterruptedException e) {}
  }

  public void run() {
    send();
  }
}

class NotificationService extends Thread {

  public void send() {
    try {
      for (int i = 0; i < 100; i++) {
        System.out.println("Sending nudge " + (i + 1));
        Thread.sleep(10);
      }
    } catch (InterruptedException e) {}
  }

  public void run() {
    send();
  }
}

class RunnableService implements Runnable {

  public void run() {
    System.out.println("Do thread stuff here");
  }
}

public class Threads {

  public static void main(String[] args) {
    // Threads by extending the Thread class
    NotificationService notificationService = new NotificationService();
    EmailService emailService = new EmailService();

    emailService.start();
    notificationService.start();

    // For getting thread priority
    System.out.println(
      "notificationService priority: " + notificationService.getPriority()
    );
    System.out.println("emailService priority: " + emailService.getPriority());

    // For setting thread priority - Highest priority doesn't gurantee execution order
    emailService.setPriority(Thread.MAX_PRIORITY);

    
    
    
    // Threads by implementing the Runnable interface
    RunnableService runnableService = new RunnableService();
    Thread t1 = new Thread(runnableService);
    t1.start();

    
    
    // Threads by implementing the Running interface through lambda functions
    Runnable runnableService2 = () -> {
      try {
        for (int i = 0; i < 100; i++) {
          System.out.println("Sending nudge " + (i + 1));
          Thread.sleep(10);
        }
      } catch (InterruptedException e) {}
    };

    Thread t2 = new Thread(runnableService2);
    t2.start();
  }
}
