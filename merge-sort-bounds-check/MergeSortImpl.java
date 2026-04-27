public class MergeSortImpl implements MergeSort {

    @Override
    public void mergeSort(String[] a, int p, int r) {
        try {
            if (a == null || p < 0 || r >= a.length || p >= r) {
                return;
            }

            int mid = (p + r) / 2;
            mergeSort(a, p, mid);
            mergeSort(a, mid + 1, r);
            merge(a, p, mid, r);

        } catch (Exception e) {
            return;
        }
    }

    private void merge(String[] a, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        String[] L = new String[n1];
        String[] R = new String[n2];

        for (int i = 0; i < n1; ++i) {
            L[i] = a[left + i];
        }
        for (int j = 0; j < n2; ++j) {
            R[j] = a[mid + 1 + j];
        }

        int i = 0, j = 0;
        int k = left;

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
