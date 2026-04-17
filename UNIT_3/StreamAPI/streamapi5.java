import java.util.*;
import java.util.stream.*;

public class streamapi5 {
    public static void main(String[] args) {
        List <Integer> l1 = List.of(34,56,67,12,54,90,20);
        // // Comparator method()
        // List<Integer> l2 = l1.stream().sorted(Comparator.reverseOrder()).toList();


        // // compare To method()
        // // y.compareTo(x) ----> dec.
        // // x.compareTo(y) ----> Asecending order.
        List<Integer> l2 = l1.stream().sorted((x,y) -> y.compareTo(x)).toList();
        System.out.println(l2);

        // // min() --> 
        int minimum = l1.stream().min((x,y) -> x.compareTo(y)).get();
        System.out.println("Minimum Elemenet: "+minimum);

        // // max() --> 
        int maximum = l1.stream().max((x,y) -> x.compareTo(y)).get();
        System.out.println("Maximum Elemenet: "+maximum);
    }
    
}
