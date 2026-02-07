/*
5 (text) [4 points] Rank the six sorting algorithms in order of how you expect their runtimes to compare
(fastest to slowest). Your ranking should be based on the asymptotic analysis of the algorithms. You may
predict a tie if you think that multiple algorithms have the same runtime. Provide a brief justification for
your ranking.
 */
public class Question5 {
    public static void main(String[] args) {
        System.out.println("From Fastest to Slowest:" +
                "\n1. Merge Sort because it is always O(n) no matter what, making it consistent and fast" +
                "\n2. Insertion Sort because its best case is O(n) and it handles large data inputs well" +
                "\n3. Bubble Sort because its best case is also O(n) and it excels at smaller data inputs" +
                "\n4. Quick Sort because its best case is n log n which is somewhat consistent as long as pivots are good" +
                "\n5. Shell Sort because it has a similar best case time complexity to Quick Sort and it handles medium sized data inputs well" +
                "\n6. Finally, Selection because while it has the most consistent operation, it does have the slowest best time complexity at O(n^2)");

    }
}
