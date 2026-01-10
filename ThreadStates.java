/*
    1) A thread can exist in one of the following states in Java:

    i) NEW
        - Thread is created but not yet started

    ii) RUNNABLE
        - Thread is ready to run
        - May be running or waiting for CPU time

    iii) BLOCKED
        - Thread is waiting to acquire a monitor lock

    iv) WAITING
        - Thread is waiting indefinitely for another thread to perform an action
        - Example: join(), wait()

    v) TIMED_WAITING
        - Thread is waiting for a specified amount of time
        - Example: sleep(), join(timeout)

    vi) TERMINATED
        - Thread has completed execution
*/
class Demo extends Thread {

  public void run() {
    try {
      Thread.sleep(1000); // TIMED_WAITING
    } catch (InterruptedException e) {}
  }

  public class ThreadStates {

    public void main(String[] args) throws Exception {
      Demo t = new Demo();
      System.out.println(t.getState()); // NEW

      t.start();
      System.out.println(t.getState()); // RUNNABLE

      Thread.sleep(100);
      System.out.println(t.getState()); // TIMED_WAITING

      t.join();
      System.out.println(t.getState()); // TERMINATED
    }
  }
}
