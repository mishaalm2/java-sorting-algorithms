public class StringMergeSort implements MergeSort {
    String[] array;

    @Override
    public void mergeSort() {
        if(array == null) return;

        mergeSort(array, 0, array.length - 1);
    }

    @Override
    public void mergeSort(String[] a, int p, int r) {
        if(a == null) return;
        try{
            if (p < r) {
                int mid = (p + r) / 2;
                mergeSort(a, p, mid);
                mergeSort(a, mid + 1, r);
                merge(a, p, mid, r);

            }
        } catch (Exception e) {


        }
    }
    public void merge(String[] a, int p, int mid, int r) {
        int n1 = mid - p + 1;
        int n2 = r - mid;

        String[] L = new String[n1];
        String[] R = new String[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = a[p + i];
        }

        for (int j = 0; j < n2; j++) {
            R[j] = a[mid + 1 + j];
        }
        int i = 0;
        int j = 0;
        int k = p;

        while (i < n1 && j < n2) {

            if (L[i].compareTo(R[j]) <= 0) {
                a[k] = L[i];
                i++;
            } else {
                a[k] = R[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            a[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            a[k] = R[j];
            j++;
            k++;
        }
    }
}
