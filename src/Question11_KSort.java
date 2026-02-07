/*
11 (code) [12 points] k-sorting. We say that an array A is k-sorted if it has the property that for every
element i in array A, i’s position in array A is at most k away from i’s position in a sorted array of the same
data. For example, the array: [1, 4, 2, 3, 5, 7, 6, 8] is 2-sorted because every element is within 2 positions
of its “correct” position in a sorted array. Any array that is k-sorted is also j-sorted for all j > k.
In this part of the assignment, you will study the question of whether it is faster to sort k-sorted data than
fully random data. You will need to write a method generateKSorted(my_array) that fills the array that is
passed as an argument with 10-sorted data (each element is within 10 positions of its correct position in the
array).
Repeat the performance experiments from problem 5, this time with 10-sorted data instead of random data.
Hint: You can use shell sort to get an approximation of a k sorted array by doing an iteration of k-sort with
k = 10.
 */
import java.util.Arrays;
public class Question11_KSort implements Question7_SortingAlgorithm{
    public static int[] generateKSorted(int[] my_array){
        int n = my_array.length;
        int gap = 10;
        if (gap <= 0) gap = 1;
        for (int i = gap; i < n; i++) {
            int tmp = my_array[i];
            int j = i;
            while (j >= gap && tmp < my_array[j - gap]) {
                my_array[j] = my_array[j - gap];
                j -= gap;
            }
            my_array[j] = tmp;
        }
        return my_array;
    }
    public int[] sorty(int[] input){
        return generateKSorted(input);
    }
    public void main(String[] args) {
        System.out.println(Arrays.toString(sorty(new int[]{3,2,5,7,6,8,4,15,978,121,85847,1,0,698,9,84,12,356,8})));
    }
}
