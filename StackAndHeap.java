/*
    1) Stack and heap both are managed by the Java Virtual Machine and they serve different purposes.
    2) Stack memory is used for:
        i) Method calls
        ii) Local variables
        iii) Function parameters
        iv) Reference to heap objects
        2.1) Memory is allocated per thread which means each thread gets its own memory block
        2.2) Follows LIFO (Last in First Out) of Stack structure
        2.3) Very fast access
        2.4) Limited size (or smaller size than heap)
        2.5) Lifetime - Method scope
        2.6) Stack memory is thread-confined.
    
    3) Heap memory is used for:
        i) Objects
        ii) Instance variables
        iii) Arrays
        3.1) Shared across all threads
        3.2) Slower than stack
        3.3) Much larger than stack
        3.4) Objects live until no reference exist
        3.5) Lifetime - Until GC removes
        3.6) Heap memory is shared and requires synchronization for thread safety.
        
    4) Some keypoints/notes:
    i) Java does NOT support pointer arithmetic
*/

class Student {
    
}

public class StackAndHeap {
    void test(){
        int a  = 5; // Stack
        Student s = new Student(); // Reference in stack, object in heap
    }
}
