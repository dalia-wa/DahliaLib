package sorting;

public class MergeSort {

    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        mergeSort(arr, 0, arr.length - 1);
    }

    private static void mergeSort(int[] arr, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] kiri = new int[n1];
        int[] kanan = new int[n2];

        for (int i = 0; i < n1; i++) {
            kiri[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            kanan[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (kiri[i] <= kanan[j]) {
                arr[k++] = kiri[i++];
            } else {
                arr[k++] = kanan[j++];
            }
        }

        while (i < n1) {
            arr[k++] = kiri[i++];
        }
        while (j < n2) {
            arr[k++] = kanan[j++];
        }
    }
}
