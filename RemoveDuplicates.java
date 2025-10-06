// Problem 7: Remove Duplicates from Array
// Description: Remove duplicate elements from an array and return unique elements.
// Algorithm:
// 1. Use a data structure like HashSet to track seen elements.
// 2. Traverse array and add each element to the set.
// 3. Convert set back to array to get unique elements.

import java.util.HashSet;
public class RemoveDuplicates {
    public static void main(String [] args) {
        {
        int[] arr= {23,23,32, 10, 10 };
        HashSet<Integer> track = new HashSet<>();
        for(int i=0;i<5;i++)
        {
            track.add(arr[i]);
        }
        Object[] newArr=track.toArray();
        for(int i=0; i<newArr.length; i++)
        {
            System.out.println(newArr[i]+" ");
        }
        }}}