package sorts.bubble_sort;

import java.util.Arrays;

public class InsertionSort {
    public static void insertionSort(int[] arr) {

        for (int i = 1; i < arr.length; i++) {
            int temp = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > temp) {
                // right shift not swap
                arr[j + 1] = arr[j];
                j--;
//                System.out.println(Arrays.toString(arr));
            }
            // because j-- we have to add 1
            arr[j + 1] = temp;
        }
    }

    public static void main(String[] args) {

        int[] myArray = {4, 2, 6, 5, 1, 3};

        insertionSort(myArray);

        System.out.println(Arrays.toString(myArray));

        /*
            EXPECTED OUTPUT:
            ----------------
            [1, 2, 3, 4, 5, 6]

         */

    }
}
