/*
    1) When an object is printed, Java internally calls the toString() method
    defined in the Object class.
    2) The default implementation of toString() returns the class name
    followed by the hashcode.
    3) The equals() method in Object class compares references using ==.
    4) To compare object contents, equals() must be overridden.
*/


class Student {
    int id;

    Student(int id) {
        this.id = id;
    }
}

class Test {
    int x;

    Test(int x) {
        this.x = x;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Test)) return false;
        Test other = (Test) obj;
        return this.x == other.x;
    }
}


public class ObjectClassMethods {
    public static void main(String[] args) {
        Student s = new Student(1);
        System.out.println(s); // calls s.toString() Student@3b07d329
        
        new Test(10).equals(new Test(10)); // true

    }
}
