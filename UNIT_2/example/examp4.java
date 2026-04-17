//Write a java program to sort a list of integer in descending order.

public class examp4 {
    public static void main(String[] args){

    }
}
import java.util.*;

public class SortDescending {
    public static void main(String[] args) {

        // Create a list of integers
        List<Integer> numbers = Arrays.asList(10, 5, 25, 18, 2, 30);

        // Sort the list in descending order
        Collections.sort(numbers, Collections.reverseOrder());

        // Print the sorted list
        System.out.println("List in Descending Order: " + numbers);
    }
}