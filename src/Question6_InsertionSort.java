/*
6 (code) [13 points] Sorting algorithms. Implement bubble sort, insertion sort, selection sort, shellsort,
quicksort, and mergesort to sort an array of integers. All your sorting algorithms must be their own class.
All of them implementing a SortingAlgorithm interface that has the following method:
• int[] sorty(int[] input);
 */
import java.util.Arrays;
public class Question6_InsertionSort implements Question7_SortingAlgorithm{
    public static int[] insert(int[] a ){
        int tmp;
        for( int p = 1; p < a.length; ++p ){
            tmp = a[p];
            int j;
            for( j = p; j > 0 && tmp < a[ j - 1 ]; j--){
                a[ j ] = a[ j - 1 ];
            }
            a[ j ] = tmp;
        }
        return a;
    }
    public int[] sorty(int[] input){
        return insert(input);
    }
    public void main(String[] args) {
        System.out.println(Arrays.toString(
                sorty(new int[]{3,2,5,7,6,8,4,15,978})
        ));
    }
}