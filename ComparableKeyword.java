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
import java.util.List;

class Student implements Comparable<Student> {

  int id;
  String name;

  Student(int id, String name) {
    this.id = id;
    this.name = name;
  }

  // Natural ordering by id
  @Override
  public int compareTo(Student other) {
    return this.id - other.id;
  }

  @Override
  public String toString() {
    return id + " " + name;
  }
}

public class ComparableKeyword {

  public static void main(String[] args) {
    List<Student> list = new ArrayList<>();
    list.add(new Student(3, "C"));
    list.add(new Student(1, "A"));
    list.add(new Student(2, "B"));
  }
}
