// Problem 6: Check if Array is Sorted
// Description: Check whether a given array is sorted in ascending order.
// Algorithm:
// 1. Traverse the array from index 0 to length-2.
// 2. If any element > next element, array is not sorted.
// 3. If loop completes without finding unsorted pair, array is sorted.
public class CheckSorted {
    public static void main(String [] args) {
     int [] arr={10,25,35,40,55};
     boolean isSorted= true;
     for (int i=0;i<arr.length - 1;){
      isSorted=false;
      break;
     }
    
    if (isSorted){
        System.out.println("The array is sorted.");
    }
      else {
          System.out.println("The array is not sorted.");
        }
    }
    
}