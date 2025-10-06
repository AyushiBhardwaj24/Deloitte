// Problem 9: Move Zeros to End
// Description: Move all zeros in the array to the end while maintaining order of non-zero elements.
// Algorithm:
// 1. Initialize a position pointer to 0.
// 2. Traverse array and move non-zero elements to position pointer.
// 3. Fill remaining positions with zeros.
public class MoveZeros {
    public static void main(String [] args) {
    {
        int[] arr={5,6,0,6,0,5,0};
        int pos=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=0)
            {
                arr[pos] = arr[i];
                pos++;
            }
        }
        while(pos<arr.length)
        {
            arr[pos]=0;
            pos++;
        }
        for(int i =0; i<arr.length; i++)
        {
            System.out.println(arr[i]+" ");
        }
    
    }}}