package dsa.algo;

import dsa.core.Comparator;
import dsa.core.Iterator;
import dsa.core.List;
import dsa.linear.DynamicArray;

public class Searching {
    private Searching() {
    }

    public static <T> int linearSearch(List<T> list, T target, Comparator<T> comparator) {
        Iterator<T> it = list.iterator();
        int index = 0;
        while (it.hasNext()) {
            if (comparator.compare(it.next(), target) == 0) {
                return index;
            }
            index++;
        }
        return -1;
    }

    public static <T> int binarySearch(DynamicArray<T> list, T target, Comparator<T> comparator) {
        int left = 0;
        int right = list.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = comparator.compare(list.get(mid), target);
            if (cmp == 0) {
                return mid;
            }
            if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static <T> int jumpSearch(DynamicArray<T> list, T target, Comparator<T> comparator) {
        int n = list.size();
        if (n == 0) {
            return -1;
        }
        int step = 1;
        while ((step + 1) * (step + 1) <= n) {
            step++;
        }

        int prev = 0;
        int bound = step < n ? step : n;
        while (comparator.compare(list.get(bound - 1), target) < 0) {
            prev = bound;
            if (prev >= n) {
                return -1;
            }
            bound += step;
            if (bound > n) {
                bound = n;
            }
        }

        for (int i = prev; i < bound; i++) {
            int cmp = comparator.compare(list.get(i), target);
            if (cmp == 0) {
                return i;
            }
            if (cmp > 0) {
                return -1;
            }
        }
        return -1;
    }
}
