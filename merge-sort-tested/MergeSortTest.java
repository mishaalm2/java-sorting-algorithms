public class MergeSortTest {
    public static void main(String[] args) {

        MSort s = new MSort();

        System.out.println("Normal Test: ");
        s.array = new String[] {"Mishaal,", null, "Abdulaziz,", "Yazeed,", "Zaid,", "Saleh,", "Hashim,"};

        System.out.println("Before: ");
        for(int i = 0; i < s.array.length; i++) {
            System.out.print(s.array[i] + " ");
        }

        s.mergeSort();
        System.out.println("\nAfter: ");
        for(int i = 0; i < s.array.length; i++) {
            System.out.print(s.array[i] + " ");
        }

        System.out.println("\n");


        System.out.println("One Element Test: ");
        s.array = new String[] {"Mishaal"};

        System.out.print("Before: ");
        for(int i = 0; i < s.array.length; i++) {
            System.out.print(s.array[i] + " ");
        }
        s.mergeSort();
        System.out.print("\nAfter: ");
        for(int i = 0; i < s.array.length; i++) {
            System.out.print(s.array[i] + " ");
        }
        System.out.println("\n");


        System.out.println("Empty Test: ");
        s.array = new String[] {};

        System.out.println("Before: (Empty)");
        s.mergeSort();
        System.out.println("After: (Empty)\n");


        System.out.println("Null Test: ");
        s.array = null;

        System.out.println("Before: null");
        s.mergeSort();
        System.out.println("After: null");
    }
}
