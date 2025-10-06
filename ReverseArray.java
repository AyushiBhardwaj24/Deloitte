// Problem 3: Reverse an Array
// Description: Reverse the elements of a given array in-place without using extra space.
// Algorithm:
// 1. Initialize two pointers: left=0, right=length-1.
// 2. Swap elements at left and right.
// 3. Increment left and decrement right.
// 4. Repeat until left >= right.
public class ReverseArray {
    public static void main(String [] args) {
       int[] arr= {23,46,32, 10, 56 };
        int len=arr.length;
        int left=0, right=len-1;
        while(left<=right)
        {
            int temp=arr[left];
            arr[left] = arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        for(int i=0;i<5;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }}