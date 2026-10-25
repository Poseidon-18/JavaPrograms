import java.util.Arrays;

public class mergesort {
    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        int[] ans = merge(arr);
        System.out.println(Arrays.toString(ans));
        
    }
    static int [] merge(int[]arr){
        if(arr.length==1){
            return arr;
        }
        int mid=arr.length/2;
        int[] left = merge(Arrays.copyOfRange(arr, 0, mid));
        int[] right = merge(Arrays.copyOfRange(arr, mid, arr.length));
        return sort(left, right);
    }
    private static int[] sort(int[] first, int[] second) {
        int[] mix = new int[first.length + second.length];

        int i = 0; // Pointer for the first array
        int j = 0; // Pointer for the second array
        int k = 0; // Pointer for the mixed array
        while (i < first.length && j < second.length) {
            if (first[i] < second[j]) {
                mix[k] = first[i];
                i++;
            } else {
                mix[k] = second[j];
                j++;
            }
            k++;
        }
        while (i < first.length) {
            mix[k] = first[i];
            i++;
            k++;
        }

        // Copy the remaining elements of the second array (if any)
        while (j < second.length) {
            mix[k] = second[j];
            j++;
            k++;
        }

        return mix;
    }

}
