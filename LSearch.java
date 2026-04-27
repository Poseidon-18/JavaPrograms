public class LSearch {
    public static void main(String[] args) {
        int[] arr1 = {1};
        int[] arr10 = {15, 88, 3, 91, 54, 22, 7, 63, 39, 10};
        int[] arr100 = {
            74, 12, 85, 33, 9, 56, 21, 99, 4, 67, 18, 30, 52, 81, 45, 11, 92, 2, 77, 36,
            5, 60, 24, 88, 14, 49, 71, 38, 95, 27, 63, 8, 50, 19, 84, 41, 6, 73, 58, 22,
            31, 66, 13, 80, 47, 94, 3, 55, 28, 69, 10, 87, 43, 76, 17, 98, 34, 61, 25, 82,
            51, 7, 89, 46, 15, 72, 37, 93, 20, 64, 1, 59, 29, 86, 44, 78, 16, 97, 35, 62,
            26, 83, 53, 90, 48, 75, 11, 96, 32, 65, 0, 57, 23, 79, 40, 70, 9, 54, 2, 68
        };
        int[] arr4 = {1, 4, 7, 4, 3};

        System.out.println("target in arr1 : " + findtarget(arr1, 4));
        System.out.println("target in arr2: " + findtarget(arr10, 15));
        System.out.println("target in arr3: " + findtarget(arr100, 9));

        int[] results = alloccur(arr4, 4);
        System.out.print("all occurrences of your target are at positions: ");
        for (int i = 0; i < results.length; i++) {
            System.out.print(results[i] + " ");
        }
        System.out.println();
    }

    public static int findtarget(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i + 1;
            }
        }
        return -1;
    }

    public static int[] alloccur(int[] arr, int alltarget) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == alltarget) {
                count = count + 1;
            }
        }

        int[] positions = new int[count];
        int currentIndex = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == alltarget) {
                positions[currentIndex] = i + 1;
                currentIndex = currentIndex + 1;
            }
        }
        return positions;
    }
}