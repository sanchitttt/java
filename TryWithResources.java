/*
    1) try with resources automatically closes resources, whereas finally requires you to close them manually.
    2) However those resources must implement the AutoCloseable class and have a close() method inside. The JVM automatically calls the close() method even if exception is occured in reverse order of resource creation.
        For ex: try (
            ResourceA a = new ResourceA();
            ResourceB b = new ResourceB();
        ) {}
            
        Close order: b.close()
        a.close()
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TryWithResources {

  public static void main(String[] args) {
    BufferedReader br = null;

    // Without try with resources
    try {
      br = new BufferedReader(new InputStreamReader(System.in));
      System.out.println(br.readLine());
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      try {
        if (br != null) br.close();
      } catch (Exception e) {
        e.printStackTrace();
      }
    }

    // With try with resources
    try (
      BufferedReader br2 = new BufferedReader(new InputStreamReader(System.in))
    ) {
      System.out.println(br.readLine());
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
