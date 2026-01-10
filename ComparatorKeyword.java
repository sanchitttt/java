/*
| Aspect              | Comparable               | Comparator                           |
| ------------------- | ------------------------ | ------------------------------------ |
| Package             | `java.lang`              | `java.util`                          |
| Implemented by      | The class itself         | A separate class / lambda            |
| Method              | `compareTo()`            | `compare()`                          |
| Number of orderings | One (natural order)      | Multiple                             |
| Modifies class      | Yes                      | No                                   |
| Used by             | `Collections.sort(list)` | `Collections.sort(list, comparator)` |

*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class NameComparator implements Comparator<Student> {

  @Override
  public int compare(Student s1, Student s2) {
    return s1.name.compareTo(s2.name);
  }
}

class Student {

  int id;
  String name;

  Student(int id, String name) {
    this.id = id;
    this.name = name;
  }
}

public class ComparatorKeyword {

  public static void main(String[] args) {
    List<Student> list = new ArrayList<>();
    list.add(new Student(3, "C"));
    list.add(new Student(1, "A"));
    list.add(new Student(2, "B"));

    Collections.sort(list, new NameComparator());

    // Using lambda functions
    Collections.sort(list, (s1, s2) -> s1.name.compareTo(s2.name));

    // or
    list.sort(Comparator.comparing(s -> s.name));
  }
}
