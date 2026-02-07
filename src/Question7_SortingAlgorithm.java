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
public interface Question7_SortingAlgorithm{
    int[] sorty(int[] input);
}
