// Write a java program using a lambda expression to print all element of a list in upper case using forEach().

import java.util.Arrays;
import java.util.List;





public class examp2 {
    public static void main(String[] args) {
        // Create a list of strings
        List<String> names = Arrays.asList("java", "python", "c++", "javascript");

        // Using lambda expression with forEach to print in uppercase
        names.forEach(name -> System.out.println(name.toUpperCase()));
    }
}


