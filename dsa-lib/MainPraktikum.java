import dsa.algo.Searching;
import dsa.algo.Sorting;
import dsa.core.Comparator;
import dsa.linear.DynamicArray;

public class MainPraktikum {
    public static void main(String[] args) {
        DynamicArray<Integer> data = new DynamicArray<>();
        data.add(30);
        data.add(10);
        data.add(20);

        Comparator<Integer> asc = (a, b) -> a - b;
        Sorting.mergeSort(data, asc);
        int idx = Searching.binarySearch(data, 20, asc);
        System.out.println("Index 20: " + idx);
    }
}