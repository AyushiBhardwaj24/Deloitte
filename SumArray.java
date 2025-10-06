// Problem 4: Sum of All Elements
// Description: Calculate the sum of all elements in a given integer array.
// Algorithm:
// 1. Initialize a variable 'sum' to 0.
// 2. Traverse the array and add each element to 'sum'.
// 3. 'sum' will contain the total after traversal.
public class SumArray {
    public static void main(String [] args) {        
    
        int[] arr= {23,46,32, 10, 56 };
        int sum=0;
        for(int i=0;i<5;i++)
        {
            sum+=arr[i];
        }
        System.out.println("Sum="+sum);
    }

 }
