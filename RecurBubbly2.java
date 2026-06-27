public class RecurBubbly2{
    // Clean wrapper function
    public static void bubbleSort(int[] arr) {
        bubble(arr, arr.length - 1, 0);
    }

    private static void bubble (int[] arr, int r, int c) {
        if (r == 0) {
            return;
        }
        if (c < r) {
            if (arr[c] > arr[c+1]) {
                int temp = arr[c];
                arr[c] = arr[c+1];
                arr[c+1] = temp;
            }
            bubble(arr, r, c + 1);
        } else {
            bubble(arr, r - 1, 0);
        }
    }

    public static void main(String [] args){
        int [] arr = {5, 2, 4, 1, 3};
        bubbleSort(arr);
        
        // Print to verify
        System.out.println(java.util.Arrays.toString(arr)); 
        // Output: [1, 2, 3, 4, 5]
    }
}