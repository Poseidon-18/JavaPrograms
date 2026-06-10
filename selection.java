import java.util.Arrays;
public class selection{

    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 3};
        selectionproc(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void selectionproc(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            // Unsorted part ka last index determine karein
            int last = arr.length - i - 1;
            
            // 0 se lekar last tak ke beech mein maximum element ka index dhundein
            int maxIndex = getMaxIndex(arr, 0, last);
            
            // Max index wale element ko last index wale element se swap karein
            swap(arr, maxIndex, last);
        }
    }

    // Array mein se max element ka index nikalne ke liye function
    static int getMaxIndex(int[] arr, int start, int end) {
        int max = start;
        for (int i = start; i <= end; i++) {
            if (arr[max] < arr[i]) {
                max = i;
            }
        }
        return max;
    }

    // Do elements ko swap karne ke liye function
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}