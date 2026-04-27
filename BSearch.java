public class BSearch {
    public static void main(String[] args) {
        int[] arr = {3, 7, 10, 15, 22, 39, 54, 63, 88, 91};
        System.out.println("applying binary search and index is " + binarySearch(arr,88));
    }

    public static int binarySearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid; 
            }

            if (arr[mid] < target) {
                start = mid + 1; 
            } else {
                end = mid - 1; 
            }
        }
        return -1; 
    }
}