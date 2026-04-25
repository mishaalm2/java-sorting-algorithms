public interface MergeSort {
    void mergeSort();
    /**
     * StringMergeSort the array of strings, a, into ascending lexicographic order using Merge sort.
     * No errors may be reported, and no exceptions may be thrown.
     * If an error is detected or an exception occurs, return without modifying the array.
     *
     * @param a The array to be sorted.
     * @param p The left index of the array.
     * @param r The right index of the array.
     */
    void mergeSort(String a[], int p, int r);
}
