/*
1 (text) [2 points] Show the step-by-step process of merging two sorted lists in using the mergesort
algorithm. The sorted lists are: [1, 2, 3, 6] and [-3, 0, 6, 7]
 */
public class Question1 {
    public static void main(String[] args) {
        System.out.println("Start:" +
                "\n[1,2,3,6] [-3,0,6,7]" +              //Starting Point
                "\n[1,2] [3,6] [-3,0] [6,7]" +          //Split both lists in half
                "\n[1] [2] [3] [6] [-3] [0] [6] [7]" +  //Split all four lists in half
                "\n[1,2] [3,6] [-3,-0] [6,7]" +         //Compare each integer with each other, and list them together in the correct order. For example: 1 compare 2, 1 goes first then 2.
                "\n[1,2,3,6] [-3,0,6,7]" +              //Compare individual integers from each list with other lists. For example: 1 compare -2, -3 goes, then 1 compare 0, 0 goes, finally 1 compare 6, 1 goes, etc...
                "\n[-3,0,1,2,3,6,6,7]" +                //All Integers have been merged in order.
                "\nEnd");
    }
}
