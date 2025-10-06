public class ArrayRotation {

    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void rotateByK(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }
    public static void main(String[] args) {
        int[] arr = {3, 46, 32, 10, 56};
        int k = 13;
        rotateByK(arr, k);

        for (int value : arr) {
            System.out.println(value); 
        }
    }
}