// Problem 8: Find Second Largest Element
// Description: Find the second largest element in an array.
// Algorithm:
// 1. Initialize two variables: largest and secondLargest.
// 2. Traverse the array.
// 3. Update largest and secondLargest appropriately.
// 4. At the end, secondLargest contains the second largest element.
import java.util.Arrays;;
public class SecondLargest {
    public static void main(String [] args) {
        int[] arr = {20,10,35,50,45,50};
        Arrays.sort(arr);
        for (int i = arr.length-2;i>=0;i--){
            if (arr[i]<arr[arr.length-1]){
                System.out.println("Second largest : "+ arr[i]);
                return;
            }
        }
        System.out.println("No Second largest element found");
    }

    
}
