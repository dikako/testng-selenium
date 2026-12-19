package dibimbing;

import java.util.ArrayList;
import java.util.List;

public class Demo {
  public static void main(String[] args) {
    List<String> array = new ArrayList<>();

    for (int i = 0; i < 10; i++) {
      wait(2000);
      try {
        throw new AssertionError("Test Error");
      } catch (AssertionError e) {
        System.out.println("Test got error" + i);
        array.add("Error " + i);
      }
    }

    System.out.println(array);
  }

  private static void wait(int n) {
    try {
      Thread.sleep(n);
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }
  }
}
