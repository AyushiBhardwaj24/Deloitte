// Problem 1: Find Maximum Element in an Array
// Description: Given an integer array, find and return the maximum element.
// Algorithm:
// 1. Initialize a variable 'max' with the first element of the array.
// 2. Traverse the array from start to end.
// 3. For each element, if it is greater than 'max', update 'max'.
// 4. After traversal, 'max' will hold the largest element.
public class MaxElement {
    public static void main(String [] args) {
int [] numbers ={10,5,45,8,25};
if (numbers == null || numbers.length == 0) {
    System.out.println("The array is empty!");
    return;
}
int max = numbers [0];
for (int i =1;i<numbers.length;i++){
    if (numbers[i]>max){
        max= numbers[i];
    }
}
System.out.println("The maximum element in the array is :" + max);

    }
} 
