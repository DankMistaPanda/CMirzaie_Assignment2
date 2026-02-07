/*
4 (text) [2 points] Show the step-by-step process of sorting a list using the shell sort algorithm. The unsorted
list is: [5, 10, 60, 0, -1, 34, 6, 10]
 */
public class Question4 {
    public static void main(String[] args) {
        System.out.println("Start:" +
                "\n[5, 10, 60, 0, -1, 34, 6, 10] Gap = 4" +
                "\n[-1, 10, 60, 0, 5, 34, 6, 10] swap 5 and -1" +
                "\n[-1, 10, 6, 0, 5, 34, 60, 10] Gap = 2 swap 60 and 6" +
                "\n[-1, 0, 6, 10, 5, 34, 60, 10] move 0 left of 10" +
                "\n[-1, 0, 5, 10, 6, 34, 60, 10] move 5 left of 6" +
                "\n[-1, 0, 5, 10, 6, 10, 60, 34] Gap = 1 move 10 left of 34" +
                "\n[-1, 0, 5, 6, 10, 10, 60, 34] move 6 left of 10" +
                "\n[-1, 0, 5, 6, 10, 10, 34, 60] move 34 left of 60" +
                "\n[-1, 0, 5, 6, 10, 10, 34, 60]");

    }
}
