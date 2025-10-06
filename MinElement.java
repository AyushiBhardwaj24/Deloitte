// Problem 2: Find Minimum Element in an Array
// Description: Given an integer array, find and return the minimum element.
// Algorithm:
// 1. Initialize a variable 'min' with the first element of the array.
// 2. Traverse the array.
// 3. Update 'min' whenever a smaller element is found.
// 4. After traversal, 'min' will hold the smallest element.
public class MinElement {
    public static void main(String [] args) {
    int [] numbers ={10,5,45,8,25};
if (numbers == null || numbers.length == 0) {
    System.out.println("The array is empty!");
    return;
}
int min = numbers [0];
for (int i =1;i<numbers.length;i++){
    if (numbers[i]<min){
        min= numbers[i];
    }
}
System.out.println("The maximum element in the array is :" + min);

    }
} 
