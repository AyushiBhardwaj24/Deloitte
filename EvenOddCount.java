// Problem 5: Count Even and Odd Numbers
// Description: Count the number of even and odd elements in an array.
// Algorithm:
// 1. Initialize counters 'even' and 'odd' to 0.
// 2. Traverse the array.
// 3. If element % 2 == 0, increment 'even'; else increment 'odd'.
// 4. After traversal, counters hold the count of even and odd numbers.
public class EvenOddCount {
    public static void main(String [] args) {
        int []numbers ={8,3,12,5,20,7,14};
        int evenCount= 0;
        int oddCount=0;
        for (int num : numbers){
            if (num%2==0){
                evenCount++;
            } else{
                oddCount++;
            }
        }
        System.out.println("Even numbers : "+evenCount);
        System.out.println("Even numbers : "+oddCount);
    }
}