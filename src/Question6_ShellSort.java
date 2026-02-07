/*
6 (code) [13 points] Sorting algorithms. Implement bubble sort, insertion sort, selection sort, shellsort,
quicksort, and mergesort to sort an array of integers. All your sorting algorithms must be their own class.
All of them implementing a SortingAlgorithm interface that has the following method:
• int[] sorty(int[] input);
 */
import java.util.Arrays;
public class Question6_ShellSort implements Question7_SortingAlgorithm{
    public static int[] shell(int[] a){
        int n = a.length;
        int tmp;
        for( int gap = n / 2; gap > 0; gap /= 2 )
            for( int i = gap; i < n; ++i ){
                tmp = a[i]; int j;
                for(j = i; j >= gap && tmp < a[j - gap]; j-=gap){
                    a[j] = a[ j - gap ];
                }
                a[j] = tmp;
            }
        return a;
    }
    public int[] sorty(int[] input){
        return shell(input);
    }
    public  void main(String[] args) {
        System.out.println(Arrays.toString(sorty(new int[]{3,2,5,7,6,8,4,15,978})));
    }
}
