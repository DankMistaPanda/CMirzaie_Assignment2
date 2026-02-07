/*
2 (text) [2 points] Show the step-by-step process of sorting a list using the insertion sort algorithm. The
unsorted list is: [-21, 5, 7, -10, 61, 8, 3, 10]
 */
import java.util.Arrays;
public class Question2 {
    public static void main(String[] args) {
        System.out.println("Start:" +
                "\nIteration 1 [-21, 5, 7, -10, 61, 8, 3, 10] p=1" +                //Starting Point
                "\nIteration 2 [-21, 5, 7, -10, 61, 8, 3, 10] p=2" +                //5 is greater than -21
                "\nIteration 3 [-21, -10, 5, 7, 61, 8, 3, 10] p=3 -10 is moved" +   //-10 is smaller than 5 so it gets moved
                "\nIteration 4 [-21, -10, 5, 7, 61, 8, 3, 10] p=4" +                //7 is greater than 5
                "\nIteration 5 [-21, -10, 5, 7, 8, 61, 3, 10] p=5 8 is moved" +     //8 is smaller than 61 so it gets moved
                "\nIteration 6 [-21, -10, 3, 5, 7, 8, 61, 10] p=6 3 is moved" +     //3 is smaller than 61 so it gets moved
                "\nIteration 7 [-21, -10, 3, 5, 7, 8, 10, 61] p=7 10 is moved");    //10 is smaller than 61 so it gets moved, thus fully sorting the array
    }
}
