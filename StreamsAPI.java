/*
    1) The Stream API is used to process collections of data in a declarative, functional-style manner.
    2) Before streams, for processing collections, there were error prone lots of loops which were harder to read and parallelize. Streams provide cleaner code, better readability, easier parallel processing in a functional programming style.
    
    3) A stream has three stages in its pipeline: Source -> Intermediate Operation -> Termination
    
    4) There are primary three ways to create a stream
        i) list.stream();          // from Collection
        ii) Arrays.stream(arr);     // from array
        iii) Stream.of(1, 2, 3);     // from values
        
    5)  Common intermediate operations: 
        filter()   // select elements
        map()      // transform elements
        sorted()   // sort
        distinct() // remove duplicates
        limit()    // restrict size
        
    6) Terminal Operations:
        forEach()
        collect()
        reduce()
        count()
        findFirst()
        anyMatch()
        
    7) Some keypoints: 
        i) Streams cannot be reused
        ii) Streams are lazy - No terminal op → no execution.
        iii) Parallel Streams:
            nums.parallelStream()
            .forEach(System.out::println);
            
            Uses multiple threads however order isn't guranteed therefore avoid with shared mutable state



        
    

*/

public class StreamsAPI {}
