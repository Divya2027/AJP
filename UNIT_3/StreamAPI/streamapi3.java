import java.util.*;
import java.util.stream.*;

public class streamapi3 {
    public static void main(String[] args) {
        List<Integer> l1 = List.of(10, 30, 40, 10, 56, 73, 80, 73);
        // // distinct() method --> distinct() is an intermediate operation that returns a stream with unique elements only.
        // l1.stream()
        //   .distinct()
        // //   .toList();
        //   .forEach(System.out::println);

        //   //.forEach(n -> System.out.print(n + " "));


        // // skip() --> The skip(n) method in Java Stream API is used to skip (ignore) the first N elements of a stream.
        // List<Integer> l2 = l1.stream()
        //                      .distinct()
        //                      .skip(3)
        //                      .toList();
        // System.out.println(l2);

        //limit() --> limit(n) returns a stream containing only the first n elements.
        List<Integer> l2 = l1.stream()
                            //  .distinct()
                            //  .skip(2)
                             .limit(3)
                          // .count();
                             .toList();
        System.out.println(l2);

        // //count() --> count() is a terminal operation that returns the total number of elements in the stream.
        // long c = l1.stream()
        //             .count();
        // System.out.println(c);

        // List<Integer> l3 = l1.stream()
        //              .filter(n -> n % 2 == 0)
        //              .limit(3)
        //              .collect(Collectors.toList());

        // System.out.println(l3);
    }
}
