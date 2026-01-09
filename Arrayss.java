/*
1) Arrays are linear data structures that store homogeneous elements.
   - Primitive arrays store values contiguously
   - Object arrays store references contiguously (objects may be scattered)

2) Drawbacks of arrays:
   2.1) Fixed size - size cannot grow or shrink
   2.2) Insertion and deletion are costly (requires shifting)
   2.3) No built-in bounds checking methods beyond length
   
3) For printing/viewing arrays:
    i) Arrays.toString(arr) - For 1D arrays
    ii) Arrays.deepToString(arr) - For multi-dimensional arrays
*/

public class Arrayss {

  public static void main(String args[]) {
    // Creation of an array
    int nums[] = { 1, 2, 3, 4, 5 };

    int nums2[] = new int[5]; // Initializes elements with zero

    // Multi-dimensional arrays
    int nums3[][] = { { 1, 2, 3 }, { 4, 5, 6 } };

    // Multi-dimensional arrays
    int nums4[][] = new int[2][3];

    // Length of an array
    int len = nums.length;

    // Jagged array - A jagged array is a 2D array where each row can have a different length.
    int nums5[][] = new int[3][];
    
    // Each row has different length
    nums5[0] = new int[2]; // row 0 → 2 columns
    nums5[1] = new int[4]; // row 1 → 4 columns
    nums5[2] = new int[3]; // row 2 → 3 columns
    
    System.out.print(nums2.toString());
  }
}
