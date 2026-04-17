import java.util.*;
import java.util.stream.*;
public class streamapi4 {
    public static void main(String[] args) {
    //     // ToArray - convert into array
    //     // it is terminal operation which is used to stream into array.
    //     List<Integer> l1 = List.of(10,26,30,50,20);
    //     Object arr[] = l1.stream().toArray();
    //    // System.out.println(arr); this type not print
    //     System.out.println(Arrays.toString(arr));
        


        // Reduce --> It is a terminal operation used to cobine all element of the stream into a single result

        List<Integer> l2 = List.of(45,12,63,10,5);

        // 1 Way ---
        // fir ele e1=45, e2=12 --> 45+12 = 57
        //than e1 =57, e2 = 63  --> 57+63 = 120
        //than e1=120, e2 = 10 --> ........

        
        l2.stream().reduce((e1,e2) -> e1+e2);

        //using Optional -->
        // agr optional use karege toh ifPresent use nhi karege
        // Optional x = l2.stream().reduce((e1,e2) -> e1+e2) .ifPresent(System.out::println); // syntax 1 for optional

        Optional x = l2.stream().reduce((e1,e2) -> e1+e2);
        System.out.println(x);  // syntax 2 for optional

        l2.stream().reduce((e1,e2) -> e1+e2) .ifPresent(System.out::println);

        // 2 way ---
        // fir ele e1=0, e2=45 --> 0+45 = 45
        //than e1 =45, e2 = 12  --> 45+12 = 57
        //than e1=57, e2 = 63 --> 57+63 = 120
        //than e1=120, e2 = 10 --> ..........
        int sum = l2.stream().reduce(0,(e1,e2) -> e1+e2);
        System.err.println(sum);

        // agr sum kara rahe h toh 0 dege or agr product kara rahe h toh 0 ki place par 1 dege.
    }
}

// important method
//filter, map, reduce
