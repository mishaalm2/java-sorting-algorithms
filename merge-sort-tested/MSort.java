public class MSort implements MergeSort {
    String[] array;

    @Override
    public void mergeSort() {
        if (array == null) return;

        String[] clone = array.clone();

        try{

            mergeSort(array, 0, array.length - 1);
        }catch (Exception e){
            for (int i = 0; i < array.length; i++) {
                array[i] = clone[i];
            }
        }
    }

    @Override
    public void mergeSort(String[] a, int p, int r) {
        if (a == null) return;



        try {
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
        int leftSize = mid - p + 1;
        int rightSize = r - mid;

        String[] L = new String[leftSize];
        String[] R = new String[rightSize];

        for (int i = 0; i < leftSize; i++) {
            L[i] = a[p + i];
        }

        for (int j = 0; j < rightSize; j++) {
            R[j] = a[mid + 1 + j];
        }
        int i = 0;
        int j = 0;
        int k = p;

        while (i < leftSize && j < rightSize) {
            if (L[i].compareTo(R[j]) <= 0) {
                a[k] = L[i];
                i++;
            } else {
                a[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < leftSize) {
            a[k] = L[i];
            i++;
            k++;
        }
        while (j < rightSize) {
            a[k] = R[j];
            j++;
            k++;
        }
    }
}
