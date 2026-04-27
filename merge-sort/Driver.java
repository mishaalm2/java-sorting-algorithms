public class Driver {
    public static void main(String[] args) {

        StringMergeSort s = new StringMergeSort();

        s.array = new String[]{"Mishaal,", "Mohammed,", "Abdulaziz,",
                "Yazeed,", "Zaid,", "Saleh,", "Hashim"};

        System.out.println("Array before sort: ");
        for (int i = 0; i < s.array.length; i++) {

            System.out.print(s.array[i] + " ");
        }
        System.out.println("\n");

        s.mergeSort();

        System.out.println("Array after sort: ");
        for (int i = 0; i < s.array.length; i++) {

            System.out.print(s.array[i] + " ");
        }

        System.out.println();

        System.out.println("Test 1: Null Array");
        s.array = null;
        s.mergeSort();
        System.out.println("Result: Did not crash! (Success)\n");


    }
}
