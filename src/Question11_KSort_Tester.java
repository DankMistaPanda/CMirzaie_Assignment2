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
import java.util.Random;
public class Question11_KSort_Tester {
    private Question7_SortingAlgorithm sa;
    Question11_KSort_Tester(Question7_SortingAlgorithm sa){
        this.sa = sa;
    }
    public double singleTest(int size){
        int[] randomArray = new int[size];
        Random r = new Random();
        for(int i=0; i<size; i++){
            randomArray[i] = r.nextInt();
        }
        int[] KSortedArray = Question11_KSort.generateKSorted(randomArray);
        long start = System.nanoTime();
        sa.sorty(KSortedArray);
        long end = System.nanoTime();
        return end-start;
    }
    public void test(int iterations, int size){
        double average = 0;
        for(int i = 0; i<iterations; i++){
            System.out.println("Iteration # " + (i+1));
            average += singleTest(size);
        }
        double finalTime = average/iterations;
        System.out.println("Sorted " + size + " Elements in: " + finalTime/1000000 + " ms");
    }
}
