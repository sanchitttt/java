/*
  1) A race condition occurs when multiple threads access or modify shared data concurrently,
    and the final outcome depends on the timing and interleaving of thread execution, making it non-deterministic.

  2) Race conditions occur because operations like read-modify-write are not atomic.
    A thread may be context-switched between these steps, allowing another thread to
    read or write the same shared data, leading to inconsistent results.

  3) The join() method only ensures that the calling thread waits until another thread
    finishes execution. It does NOT prevent race conditions, because threads may still
    execute concurrently on shared data.

  4) Preventing race conditions requires proper synchronization mechanisms such as
    synchronized blocks, locks, or atomic variables.
    
    Thread A: LOAD count (count = 5)
    --- context switch ---
    Thread B: LOAD count (count = 5)
    Thread B: ADD 1 → STORE (count = 6)
    --- context switch ---
    Thread A: ADD 1 → STORE (count = 6) ❌
    
    
  5) Other Keypoints:
    When no two threads can access same resource at a time phenomenon is also called as mutual exclusion.
*/

class Counter {

  int count = 0;

  void increment() {
    count++; // NOT atomic
  }
}

public class RaceConditions {

  public static void main(String[] args) throws InterruptedException {
    Counter counter = new Counter();

    Thread t1 = new Thread(() -> {
      for (int i = 0; i < 30000; i++) {
        System.out.println("T1 executing...");
        counter.increment();
    }
});

Thread t2 = new Thread(() -> {
    for (int i = 0; i < 30000; i++) {
          System.out.println("T2 executing...");
        counter.increment();
      }
    });

    t1.start();
    t2.start();
    
    /* */
    // todo: Doubt
    t1.join(); // Makes the main thread wait for this thread to finish executing, however it completely doesn't make the counter value accurate and thread safe
    t2.join(); // Makes the main thread wait for this thread to finish executing

    /*
        1) In order to fully avoid this race condition
    */
    System.out.println(counter.count); // Isn't 2000 everytime
  }
}
