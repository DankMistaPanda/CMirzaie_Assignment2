/*
6 (code) [13 points] Sorting algorithms. Implement bubble sort, insertion sort, selection sort, shellsort,
quicksort, and mergesort to sort an array of integers. All your sorting algorithms must be their own class.
All of them implementing a SortingAlgorithm interface that has the following method:
• int[] sorty(int[] input);
 */
import java.util.Arrays;
public class Question6_MergeSort implements Question7_SortingAlgorithm{
    public  int[] mergesort(int[] a) {
        if (a.length <= 1) return a;
        int mid = a.length / 2;
        int[] left = new int[mid];
        int[] right = new int[a.length - mid];
        for (int i = 0; i < mid; i++) left[i] = a[i];
        for (int i = mid; i < a.length; i++) right[i - mid] = a[i];
        left = mergesort(left);
        right = mergesort(right);
        return merge(left, right);
    }
    private int[] merge(int[] l1, int[] l2) {
        int[] l3 = new int[l1.length + l2.length];
        int i = 0, j = 0, k = 0;
        while (i < l1.length && j < l2.length) {
            if (l1[i] <= l2[j]) {
                l3[k++] = l1[i++];
            } else {
                l3[k++] = l2[j++];
            }
        }
        while (i < l1.length) l3[k++] = l1[i++];
        while (j < l2.length) l3[k++] = l2[j++];
        return l3;
    }
    public int[] sorty(int[] input) {
        return mergesort(input);
    }
    public void main(String[] args) {
        System.out.println(Arrays.toString(
                sorty(new int[]{3,2,5,7,6,8,4,15,978})
        ));
    }
}