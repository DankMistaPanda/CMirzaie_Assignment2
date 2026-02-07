/*
7 (code) [20 points] Performance testing framework. Write a Tester class to do a performance
comparison of your sorting algorithms. Your Tester class should have at least the following helper
functions:
• Tester(SortingAlgorithm sa): A constructor for the Tester that takes as parameter the sorting
algorithm to be tested
• double singleTest(int size): Should create an array of integers of the given size. Fill it with random
numbers and run the sorting algorithm’s sorty method. It should record and return the time it takes
to sort the array.
• void test(int iterations, int size): Should run the singleTest method as many times as the number of
iterations provided and print to the console the average time the algorithm takes to sort an array of
the given size.
 */
import java.util.Random;
public class Question7_Tester {
    private Question7_SortingAlgorithm sa;
    Question7_Tester(Question7_SortingAlgorithm sa){
        this.sa = sa;
    }
    public double singleTest(int size){
        int[] randomArray = new int[size];
        Random r = new Random();
        for(int i=0; i<size; i++){
            randomArray[i] = r.nextInt();
        }
        long start = System.nanoTime();
        sa.sorty(randomArray);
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
