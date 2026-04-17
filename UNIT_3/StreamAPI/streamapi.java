import java.util.stream.*;
import java.util.*;

public class streamapi {
    public static void main(String[] args) {
        // // int ke liye
        int[] arr = {3,5,2,8,9,6,5,1};
        IntStream s = Arrays.stream(arr);
        s.forEach(x-> System.out.print(x+" "));
        // string ke liye
        String[] arr1 = {"hello", "java" ,"c++"};
        Stream<String> s5 = Arrays.stream(arr1);
        System.out.println();
        s5.forEach(x-> System.out.print(x+" "));
        System.out.println();


        // // // 2. values
        // Stream<Integer> s2=Stream.of(2,6,45,34);
        // Stream<String> s4 =Stream.of("hello", "java");
        // s2.forEach(x-> System.out.print(x+" "));
        // System.out.println();
        // s4.forEach(x-> System.out.print(x+" "));
        // System.out.println();


       // //3. collection

        List<Integer> l3 = new ArrayList<>();
        l3.add(45);
        l3.add(89);
        l3.add(20);
        l3.add(70);

        // Stream<Integer> s3 = l3.stream();
// //using filter opration
        // List<Integer> l4 =s3.filter(x-> x%2==0).collect(Collectors.toList());
        // List<Integer> l4 =l3.stream().filter(x-> x%2==0).collect(Collectors.toList());
        
// //using map opration 
        List<Integer> l4 =l3.stream()
                            //.filter(x-> x%2==0)
                            .map(x->x*x)
                            .collect(Collectors.toList());


        // // print original list
        // s3.forEach(x-> System.out.print(x+ " "));
        // System.out.println();

        // print filtered list
        System.out.println(l4);

    }
}
