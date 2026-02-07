/*
3 (text) [2 points] Show the step-by-step process of sorting a list using the quicksort sort algorithm. The
unsorted list is: [-5, 4, 2, 619, 11, 5, 620, -3]
 */
public class Question3 {
    public static void main(String[] args) {
        System.out.println("Start:" +
                "\n[-5, 4, 2, 619, 11, 5, 620, -3]" +
                "\n[-5, 4, 2, -3, 11, 5, 620, 619] Pivot is 619" +
                "\n[-5, 4, 2, -3, 11, 5, 619, 620] swap 620 with 619" +
                "\n[-5, 4, 5, -3, 11, 2, 619, 620] Pivot is 2" +
                "\n[-5, -3, 5, 4, 11, 2, 619, 620] swap 4 and -3" +
                "\n[-5, -3, 2, 4, 11, 5, 619, 620] swap 5 with pivot 2" +
                "\n[-5, -3, 11, 4, 2, 5, 619, 620] pivot is 2" +
                "\n[-5, -3, 4, 11, 2, 5, 619, 620] swap 11 with 4" +
                "\n[-5, -3, 4, 2, 11, 5, 619, 620] swap 11 with pivot 2" +
                "\n[-5, -3, 4, 2, 5, 11, 619, 620] Pivot is 11" +
                "\n[-5, -3, 2, 4, 5, 11, 619, 620] Pivot is 4");
    }
}
