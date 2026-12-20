package dsa.algo;

import dsa.core.Comparator;
import dsa.linear.DynamicArray;

public class Sorting {
    private Sorting() {
    }

    public static <T> void bubbleSort(DynamicArray<T> list, Comparator<T> comparator) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (comparator.compare(list.get(j), list.get(j + 1)) > 0) {
                    T temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public static <T> void insertionSort(DynamicArray<T> list, Comparator<T> comparator) {
        int n = list.size();
        for (int i = 1; i < n; i++) {
            T key = list.get(i);
            int j = i - 1;
            while (j >= 0 && comparator.compare(list.get(j), key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    public static <T> void mergeSort(DynamicArray<T> list, Comparator<T> comparator) {
        if (list.size() <= 1) {
            return;
        }
        mergeSortRange(list, 0, list.size() - 1, comparator);
    }

    private static <T> void mergeSortRange(DynamicArray<T> list, int left, int right, Comparator<T> comparator) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSortRange(list, left, mid, comparator);
        mergeSortRange(list, mid + 1, right, comparator);
        merge(list, left, mid, right, comparator);
    }

    private static <T> void merge(DynamicArray<T> list, int left, int mid, int right, Comparator<T> comparator) {
        DynamicArray<T> temp = new DynamicArray<>(right - left + 1);
        int i = left;
        int j = mid + 1;

        while (i <= mid && j <= right) {
            if (comparator.compare(list.get(i), list.get(j)) <= 0) {
                temp.add(list.get(i++));
            } else {
                temp.add(list.get(j++));
            }
        }
        while (i <= mid) {
            temp.add(list.get(i++));
        }
        while (j <= right) {
            temp.add(list.get(j++));
        }
        for (int k = 0; k < temp.size(); k++) {
            list.set(left + k, temp.get(k));
        }
    }
}
