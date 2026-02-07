/*
8 (code) [20 points] Performance comparison. Write a Performance class to do a performance comparison
of your sorting algorithms. Your Performance class should have at least the following function:
• void main(): A main function that runs the Tester.test() method with 20 iterations for each algorithm
for each of the following array sizes: 100, 500, 1000, 2000, 5000, 10000, 20000, 75000, 150000
and produces a .txt file report with the results. Be patient, but not too patient. There should be no
need to run your code for hours.
Sample report
Sorting algorithm – Bubble sort
Sorted 100 elements in x ms (avg)
Sorted 500 elements in x ms (avg)
Sorted 1000 elements in x ms (avg)
Sorted 2000 elements in x ms (avg)
Sorted 5000 elements in x ms (avg)
Sorted 10000 elements in x ms (avg)
Sorted 20000 elements in x ms (avg)
Sorted 75000 elements in x ms (avg)
Sorted 150000 elements in x ms (avg)
Sorting algorithm – Quick sort
Sorted 100 elements in x ms (avg)
Sorted 500 elements in x ms (avg)
Sorted 1000 elements in x ms (avg)
Sorted 2000 elements in x ms (avg)
Sorted 5000 elements in x ms (avg)
Sorted 10000 elements in x ms (avg)
Sorted 20000 elements in x ms (avg)
Sorted 75000 elements in x ms (avg)
Sorted 150000 elements in x ms (avg)
 */
import java.io.PrintWriter;
import java.io.FileNotFoundException;
public class Question8_Performance{
    public static void execute(Question7_SortingAlgorithm sa, PrintWriter out){
        int iterations = 20;
        Question7_Tester t = new Question7_Tester(sa);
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
            PrintWriter out = new PrintWriter("performance_report.txt");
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
            System.out.println("Performance report written to performance_report.txt");
        }catch (FileNotFoundException e){
            System.out.println("Error creating output file.");
        }
    }
}
