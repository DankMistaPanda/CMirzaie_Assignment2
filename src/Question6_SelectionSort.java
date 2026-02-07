/*
6 (code) [13 points] Sorting algorithms. Implement bubble sort, insertion sort, selection sort, shellsort,
quicksort, and mergesort to sort an array of integers. All your sorting algorithms must be their own class.
All of them implementing a SortingAlgorithm interface that has the following method:
• int[] sorty(int[] input);
 */
import java.util.Arrays;
public class Question6_SelectionSort implements Question7_SortingAlgorithm{
    public int[] select(int[] a) {
        for (int i = 0 ; i < a.length ; i++){
            int minIndex = i;
            for (int j = i ; j < a.length; j++)
                if (a[j] < a[minIndex]){
                    minIndex = j;
                }
            int tmp = a[i];
            a[i] = a[minIndex];
            a[minIndex] = tmp;
        }
        return a;
    }
    public int[] sorty(int[] input){
        return select(input);
    }
    public void main(String[] args) {
        System.out.println(Arrays.toString(
                sorty(new int[]{3,2,5,7,6,8,4,15,978})
        ));
    }
}