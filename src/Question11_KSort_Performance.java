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
import java.io.PrintWriter;
import java.io.FileNotFoundException;
public class Question11_KSort_Performance{
    public static void execute(Question7_SortingAlgorithm sa, PrintWriter out){
        int iterations = 20;
        Question11_KSort_Tester t = new Question11_KSort_Tester(sa);
        int[] sizes = {100, 500, 1000, 2000, 5000, 10000, 20000, 75000, 150000};
        for (int size : sizes) {
            double avg = 0.0;
            for (int i = 0; i < iterations; i++) {
                avg += t.singleTest(size);
            }
            avg /= iterations;
            out.println("Sorted " + size + " elements in " + avg + " ms (avg)");
        }
        out.println();
    }
    public static void main(String[] args){
        try{
            PrintWriter out = new PrintWriter("ksort_performance_report.txt");

            out.println("Sorting algorithm – Bubble sort");
            execute(new Question6_BubbleSort(), out);
            out.println("Sorting algorithm – Insertion sort");
            execute(new Question6_InsertionSort(), out);
            out.println("Sorting algorithm – Selection sort");
            execute(new Question6_SelectionSort(), out);
            out.println("Sorting algorithm – Shell sort");
            execute(new Question6_ShellSort(), out);
            out.println("Sorting algorithm – Quick sort");
            execute(new Question6_QuickSort(), out);
            out.println("Sorting algorithm – Merge sort");
            execute(new Question6_MergeSort(), out);
            out.close();
            System.out.println("Performance report written to ksort_performance_report.txt");
        }catch (FileNotFoundException e){
            System.out.println("Error creating output file.");
        }
    }
}
