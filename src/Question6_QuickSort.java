/*
6 (code) [13 points] Sorting algorithms. Implement bubble sort, insertion sort, selection sort, shellsort,
quicksort, and mergesort to sort an array of integers. All your sorting algorithms must be their own class.
All of them implementing a SortingAlgorithm interface that has the following method:
• int[] sorty(int[] input);
 */
import java.util.Arrays;
public class Question6_QuickSort implements Question7_SortingAlgorithm{
    public int[] quick(int[] a) {
        quick(a, 0, a.length - 1);
        return a;
    }
    private void quick(int[] a, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(a, low, high);
            quick(a, low, pivotIndex - 1);
            quick(a, pivotIndex + 1, high);
        }
    }
    private int partition(int[] a, int low, int high) {
        int pivot = a[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (a[j] <= pivot) {
                i++;
                int tmp = a[i];
                a[i] = a[j];
                a[j] = tmp;
            }
        }
        int tmp = a[i + 1];
        a[i + 1] = a[high];
        a[high] = tmp;
        return i + 1;
    }
    public int[] sorty(int[] input) {
        return quick(input);
    }
    public void main(String[] args) {
        System.out.println(Arrays.toString(
                sorty(new int[]{3,2,5,7,6,8,4,15,978})
        ));
    }
}