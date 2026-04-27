import java.util.Arrays;

public class Driver {
    public static void main(String[] args) {

        MergeSort sorter = new MergeSortImpl();

        // Test 1: Standard Array
        String[] arr1 = {"Zebra", "Apple", "Mango", "Banana", "Cat"};
        System.out.println("Original: " + Arrays.toString(arr1));
        sorter.mergeSort(arr1, 0, arr1.length - 1);
        System.out.println("Sorted: " + Arrays.toString(arr1));
        System.out.println("\n");

        // Test 2: Exception/Error Handling - Null Array
        String[] arr2 = null;
        sorter.mergeSort(arr2, 0, 5);
        System.out.println("Null array tested successfully (No exception thrown).");


        /*
        // Test 3: Exception/Error Handling - Out of Bounds
        String[] arr3 = {"Dog", "Bird"};
        System.out.println("Original Bounds Test: " + Arrays.toString(arr3));
        sorter.mergeSort(arr3, -1, 5);
        System.out.println("After Out of Bounds call (Should be unmodified): " + Arrays.toString(arr3));
         */

    }
}
