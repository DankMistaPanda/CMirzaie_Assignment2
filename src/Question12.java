/*
12 (text) [5 points] Make a graph comparing the runtimes of the six algorithms.
Write a short summary of what you observed in your experiments. Did the algorithms have the same ranking
on 10-sorted data as on random data? Which algorithm(s) performed significantly differently? Why?
Note that: You will find the same issue as in problem 9. Once you get this issue, explain what it means.
Hint on Measuring time:
Inside your single test method, you will generate an array of random data of length N and time how long it
takes to sort the data using the sorting algorithm. You should NOT include the time it takes to generate the
random data. To do this record the system time before calling the sort() method, run the method to sort the
data, and record the system time after calling the method.
long start_time = System.nanoTime();
sorting.sorty(my_array);
long end_time = System.nanoTime();
These values are in nanoseconds. You will need to convert it to milliseconds.
Extra credit (10 points): Make the graphs comparing the runtimes of the six algorithms on java. You can
use JFreeChart (See https://www.jfree.org/jfreechart/samples.html).
*/
public class Question12 {
    public static void main(String[] args) {
        System.out.println("(See \"CMirzaie_Assignment2_Question9.pdf\" for graph.)" +
                "\nThe rankings did not stay the same going from random data to k-sorted data." +
                "\nInsertion Sort improved drastically and became one of the fastest algorithms. Assumably the less inversions, the more linear time." +
                "\nQuick Sort did significantly worse which is likely due to the pivots not working as well on a partially sorted data set." +
                "\nBubble Sort improved slightly but still remained one of the slowest algorithms." +
                "\nSelection Sort barely changed due to its constant O(n^2)." +
                "\nMerge Sort was consistently strong as always, it did not seem to change much." +
                "\nFinally, Shell Sort also kept its high performance since it literally uses K-sorting." +
                "");
    }
}
