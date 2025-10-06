// Problem 11: Find Pair with Given Sum
// Description: Find if there exists a pair of numbers in the array whose sum equals a given target.
// Algorithm:
// 1. Use two nested loops to check each pair (or use HashSet for optimization).
// 2. If a pair sums to target, return true.
// 3. If no pair found after traversal, return false.
import java.util.HashSet;

public class PairSum {
    public static boolean hasPairWithSum(int[] arr, int target) {
        HashSet<Integer> seen = new HashSet<>();
        for (int num : arr) {
            int complement = target - num;
            if (seen.contains(complement)) {
                return true; 
            }
            seen.add(num);
        }
        return false; 
    }

    public static void main(String[] args) {
        int[] arr = {3, 46, 32, 10, 56};
        int target = 42;
        
        boolean result = hasPairWithSum(arr, target);
        System.out.println(result); 
    }
}