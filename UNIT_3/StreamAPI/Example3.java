import java.util.*;
import java.util.stream.*;

public class Example3 {
    public static void main(String[] args) {
        List <Integer> l1 = List.of(31,-5,62,-1,7,96);
        // 1. to extract the name of all student from a list of Student object using map()



        //2. to filter number greater than 50 from a list of integers and store them in a new list
        List <Integer> l2 = l1.stream()
                              .filter(x-> x>50)
                              .collect(Collectors.toList());
        System.out.println("Greater than 50 Element: "+l2);

        //3. filter positive numbers greater than 20 from a list of integer
        List <Integer> l3 = l1.stream().filter(x -> x>20).collect(Collectors.toList());
        System.out.println(l3);

        //4. 
        List <String> l4 = List.of("Helloo","Apple","World", "hii");
        List <String> l5 = l4.stream().filter(s -> s.startsWith("A")).collect(Collectors.toList());
        System.out.println(l5);

        //5. 
        List <String> l6 = l4.stream().filter(s -> s.endsWith("A")).collect(Collectors.toList());
        System.out.println(l6);

        // 6. 
        List<Integer> l7 = l1.stream().filter(x -> x>0).collect(Collectors.toList());
        System.out.println(l7);

        //7. 
        List<Integer> l8 = l1.stream().filter(x -> x%2 == 1).collect(Collectors.toList());
        System.out.println(l8);

        //8.
        List<String> l9 = l4.stream().filter(s -> s.contains("A")).collect(Collectors.toList());
        System.out.println(l9);
       
        //9.
        List <String> l10 = l4.stream().filter(s -> s.length() >5).collect(Collectors.toList());
        System.out.println(l10);

        //10. 
        List <Integer> l11 = l1.stream().filter(x -> x%3 == 0).collect(Collectors.toList());
        System.out.println(l11);

        //11.
        List <String> l12 = l4.stream().map(x-> x.toUpperCase()).collect(Collectors.toList());
        System.out.println(l12);

        //12.Add 10 to each element of a list using map()
        List <Integer> l13 = l1.stream().map(x -> x+10).collect(Collectors.toList());
        System.out.println(l13);

        //13.Find the length of each string in a list using map()
        List <Integer> l14 = l4.stream().map(s -> s.length()).toList();
        System.out.println(l14);

        //14.Extract the first character from each string using map().
        List<Character> l15 = l4.stream().map(s -> s.charAt(0)).toList();
        System.out.println(l15);

        //15. from a list of integer, replace all negative numbers with 0 using map().
        int sum = l1.stream().map((a) -> a<0 ? 0:a).reduce(0,Integer::sum);
        System.out.println("all replace negative numbers with 0 and find the sum: "+sum);

        //16. Given a list integer, convert each number into its square
        List <Integer> l16 = l1.stream().map(x -> x*x).toList();
        System.out.println(l16);

        //17. Given a list of integer, create a new list where each element is doubled
        List <Integer> l17 = l1.stream().map(x -> x*2).toList();
        System.out.println(l17);



    }
    
}
