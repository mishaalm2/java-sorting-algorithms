public class MergeSortTest { // Defines the main driver class used to execute and test the sorting program.
    public static void main(String[] args) { // The main entry point where the Java application begins execution.

        MSort s = new MSort(); // Creates a new instance of the MSort class to access its sorting methods.

        // ====================================================================================
        // NORMAL TEST
        // Purpose: Validates the core functionality of the sorting algorithm on standard data.
        // Relates to MSort: Tests the full recursive division and alphabetical comparison logic.
        // ====================================================================================
        System.out.println("Normal Test: "); // Prints the title for the standard array test to the console.
        s.array = new String[] {"Mishaal,", "Mohammed,", "Abdulaziz,", "Yazeed,", "Zaid,", "Saleh,", "Hashim,"}; // Assigns a standard, unsorted array of multiple strings.

        System.out.println("Before: "); // Prints a label indicating the un-sorted state.
        for(int i = 0; i < s.array.length; i++) { // Loops through every element in the current array.
            System.out.print(s.array[i] + " "); // Prints the current element followed by a space on the same line.
        } // Ends the before-printing loop.

        s.mergeSort(); // Calls the sorting method which successfully sorts this normal array.

        System.out.println("\nAfter: "); // Moves to a new line and prints a label for the sorted state.
        for(int i = 0; i < s.array.length; i++) { // Loops through every element in the now-sorted array.
            System.out.print(s.array[i] + " "); // Prints each sorted element in alphabetical order.
        } // Ends the after-printing loop.

        System.out.println("\n"); // Prints double newlines for visual spacing between tests.

        // ====================================================================================
        // ONE ELEMENT TEST
        // Purpose: Validates behavior when the array is already as small as possible.
        // Relates to MSort: Tests the base case 'if (p < r)' which safely skips the logic for size 1.
        // ====================================================================================
        System.out.println("One Element Test: "); // Prints the title for the single-element test.
        s.array = new String[] {"Mishaal"}; // Overwrites the array to hold only one single string.

        System.out.print("Before: "); // Prints a label indicating the state before sorting.
        for(int i = 0; i < s.array.length; i++) { // Loops through the single element.
            System.out.print(s.array[i] + " "); // Prints the single element.
        } // Ends the loop.

        s.mergeSort(); // Calls the sorting method (will safely do nothing since it's size 1).

        System.out.print("\nAfter: "); // Moves to a new line and prints the after label.
        for(int i = 0; i < s.array.length; i++) System.out.print(s.array[i] + " "); // Prints the unmodified single element.
        System.out.println("\n"); // Prints newlines for spacing.

        // ====================================================================================
        // EMPTY TEST
        // Purpose: Validates boundary conditions when given an array of size 0.
        // Relates to MSort: Prevents an OutOfBounds error because 'if (p < r)' fails immediately.
        // ====================================================================================
        System.out.println("Empty Test: "); // Prints the title for the empty array test.
        s.array = new String[] {}; // Overwrites the array to be completely empty (0 length).

        System.out.println("Before: (Empty)"); // Manually prints empty status since a loop won't run.
        s.mergeSort(); // Calls the sort method (safely skipped due to size 0).
        System.out.println("After: (Empty)\n"); // Manually prints empty status after the sort.

        // ====================================================================================
        // NULL TEST
        // Purpose: Directly satisfies the lab requirement: "no exceptions may be thrown."
        // Relates to MSort: Tests the 'if (array == null) return;' safety check to prevent a crash.
        // ====================================================================================
        System.out.println("Null Test: "); // Prints the title for the null array test.
        s.array = null; // Destroys the array reference completely, making it null.

        System.out.println("Before: null"); // Manually prints null status.
        s.mergeSort(); // Calls the sort method (caught immediately by the null check, no crash).
        System.out.println("After: null"); // Manually prints null status.
    } // Ends the main method.
} // Ends the MergeSortTest class.
