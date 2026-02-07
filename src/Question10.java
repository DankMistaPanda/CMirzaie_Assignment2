/*
10 (text) [7 points] Write a short summary of what you observed in your experiments. What did you notice
about the relative performance of the different algorithms? Did the actual performance always match up to
the ranking you predicted on question 6 based on the asymptotic analysis? Why or why not?
 */
public class Question10 {
    public static void main(String[] args) {
        System.out.println("I noticed that Quick Sort performed faster than Merge Sort even though they have the same time complexity. " +
                "\nInsertion Sort performed better than Bubble Sort and Selection Sort for the smaller inputs but this did not continue into the larger inputs." +
                "\nEven though Bubble Sort has a best case of O(n) time complexity, did not perform very well and became extremely slow as the input size increased." +
                "\nShell Sort performed much better than I predicted by scaling efficiently and outperforming half of the other algorithms." +
                "\nWhile Selection Sort was very consistent across input sizes, it was still slower than others due to O(n^2) time complexity." +
                "\nMy hypothesis was decently accurate, however it did not match up exactly to the ordering of the test." +
                "\nWhen I initially plotted the values on a graph in Excel, half the algorithms were on the floor looking like they take no time." +
                "\nHowever, by going into Excel and changing the Y axis to use LOG, the values were scaled for better viewing.");
    }
}