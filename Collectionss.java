/*
    1) The JCF (Java Collection Framework) is part of the java.util package and provides a set of ready-to-use classes and 
    interfaces for storing and manipulating groups of objects. Collections are dynamic — meaning they can grow or shrink in 
    size and they come with built-in methods for common operations. They also follow a consistent design, which means once 
    you learn how to use one collection, you can quickly adapt to others.
    
    2) The Java Collections Framework isn’t just a random set of classes it’s an organized hierarchy.
    3) At the top sits the Iterable interface, which allows objects to be looped through using the enhanced for-each loop. Then comes the Collection interface, which represents a group of elements and defines basic operations like adding, removing, checking size, and clearing elements.
    From Collection, the hierarchy splits into three main branches:
        i) List: ordered collections that can have duplicate elements.
        ii) Set: unordered collections that do not allow duplicates.
        iii) Queue: collections designed to hold elements before processing.
        Alongside these is the Map interface, which isn’t technically a subtype of Collection but is still part of the framework. 
        A Map stores data in key-value pairs, ensuring that each key is unique.
        
    4) List further includes:
        i) ArrayList:  internally backed by a dynamic array, offering fast random access but slower insertions and deletions in the middle.
        ii) LinkedList:  based on a doubly linked list, making insertions and deletions faster but random access slower.
        iii) Vector similar to ArrayList but synchronized, meaning it’s thread safe (however, it’s considered outdated for most use cases).
        
    5) Sets further include:
        i) HashSet: uses hashing for storage; elements are unordered and operations are very fast
        ii) LinkedHashSet: similar to HashSet but maintains the order in which elements are inserted.
        iii) TreeSet: stores elements in a sorted (ascending) order using a balanced binary search tree, but with slower insertion and lookup times compared to hash-based sets.
        
    6) Maps
        i) HashMap: fast lookups with no guaranteed order of keys.
        ii) LinkedHashMap: maintains insertion order of keys.
        iii) TreeMap: keeps keys sorted in ascending order.
        
    https://static.takeuforward.org/content/-7YLHMTx1

*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;

public class Collectionss {

  public static void main(String[] args) {
    /* ===================== LIST ===================== */

    // 1 ArrayList
    List<Integer> arrayList = new ArrayList<>(Arrays.asList(1, 2, 3));
    arrayList.add(4); // add
    arrayList.remove(1); // remove by index
    arrayList.set(1, 99); // update
    System.out.println("ArrayList: " + arrayList);
    System.out.println("Get index 1: " + arrayList.get(1));

    // 2 LinkedList
    LinkedList<String> linkedList = new LinkedList<>();
    linkedList.add("A");
    linkedList.addFirst("B"); // add at head
    linkedList.addLast("C"); // add at tail
    linkedList.removeFirst(); // remove from head
    System.out.println("LinkedList: " + linkedList);

    // 3 Vector (legacy, synchronized)
    Vector<Integer> vector = new Vector<>();
    vector.add(10);
    vector.add(20);
    System.out.println("Vector: " + vector);

    /* ===================== SET ===================== */

    // 4 HashSet (unordered)
    Set<Integer> hashSet = new HashSet<>();
    hashSet.add(3);
    hashSet.add(1);
    hashSet.add(2);
    hashSet.add(2); // duplicates ignored
    System.out.println("HashSet: " + hashSet);

    // 5 LinkedHashSet (insertion order)
    Set<Integer> linkedHashSet = new LinkedHashSet<>();
    linkedHashSet.add(3);
    linkedHashSet.add(1);
    linkedHashSet.add(2);
    System.out.println("LinkedHashSet: " + linkedHashSet);

    // 6 TreeSet (sorted)
    Set<Integer> treeSet = new TreeSet<>();
    treeSet.add(3);
    treeSet.add(1);
    treeSet.add(2);
    System.out.println("TreeSet: " + treeSet);

    /* ===================== MAP ===================== */

    // 7 HashMap (no order)
    Map<Integer, String> hashMap = new HashMap<>();
    hashMap.put(1, "One");
    hashMap.put(2, "Two");
    hashMap.put(3, "Three");
    System.out.println("HashMap: " + hashMap);
    System.out.println("Get key 2: " + hashMap.get(2));

    // 8 LinkedHashMap (insertion order)
    Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
    linkedHashMap.put(1, "One");
    linkedHashMap.put(2, "Two");
    linkedHashMap.put(3, "Three");
    System.out.println("LinkedHashMap: " + linkedHashMap);

    // 9 TreeMap (sorted by key)
    Map<Integer, String> treeMap = new TreeMap<>();
    treeMap.put(3, "Three");
    treeMap.put(1, "One");
    treeMap.put(2, "Two");
    System.out.println("TreeMap: " + treeMap);
  }
}
