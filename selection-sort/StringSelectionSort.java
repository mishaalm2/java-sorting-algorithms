public class StringSelectionSort implements SelectionSort {
    String[] = array;
}

@Override
public void selectionSort(String a[]) {
    int n = a.length;
    for (int i = 0; i < n - 1; i++) {
        int minIndex = i;
        for (int j = i + 1; j < n; j++) {
            if (a[j].compareTo(a[minIndex]) < 0) {
                minIndex = j;
            }
        }
        String temp = a[minIndex];
        a[minIndex] = a[i];
        a[i] = temp;
        }


}
