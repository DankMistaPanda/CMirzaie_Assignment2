/*
6 (code) [13 points] Sorting algorithms. Implement bubble sort, insertion sort, selection sort, shellsort,
quicksort, and mergesort to sort an array of integers. All your sorting algorithms must be their own class.
All of them implementing a SortingAlgorithm interface that has the following method:
• int[] sorty(int[] input);
 */
import java.util.Arrays;
public class Question6_BubbleSort implements Question7_SortingAlgorithm{
    public int[] bubble(int[] a) {
        int n = a.length;
        int tmp;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (a[j + 1] < a[j]) {
                    // swap adjacent elements
                    tmp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = tmp;
                }
            }
        }
        return a;
    }

    public int[] sorty(int[] input){
        return bubble(input);
    }
    public void main(String[] args) {
        System.out.println(Arrays.toString(
                sorty(new int[]{3,2,5,7,6,8,4,15,978})
        ));
    }
}