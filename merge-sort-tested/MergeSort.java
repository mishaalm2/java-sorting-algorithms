public interface MergeSort { // Defines a public interface, acting as a mandatory contract for any class that implements it

    void mergeSort(); // Declares a parameterless method intended to trigger the sort on a class-level array variable

    /**
     * Sort the array of strings, a, into ascending lexicographic order using Merge sort.
     * No errors may be reported, and no exceptions may be thrown.
     * If an error is detected or an exception occurs, return without modifying the array.
     *
     * @param a The array to be sorted.
     * @param p The left index of the array.
     * @param r The right index of the array.
     */
    void mergeSort(String a[], int p, int r); // Declares the main recursive method that accepts the array and its boundary indices to perform the split and merge operations
}
