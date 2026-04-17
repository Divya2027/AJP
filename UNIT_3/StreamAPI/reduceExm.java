import java.util.List;
import java.util.Optional;
import java.util.stream.*;
public class reduceExm {
    public static void main(String[] args) {
        List<Integer> l1 = List.of(45,12,63,10,5);
        // 1. find product of all element
        int product = l1.stream().reduce(0,(e1,e2) -> e1+e2);
        System.err.println("Product of the list: "+product);

        // 2 find maximum using reduce()
        Optional max = l1.stream().reduce((e1,e2) -> Math.max(e1,e2)); // max method 1
        System.out.println("Maximum value of the list using Optional: "+max);

        int max1 = l1.stream().reduce(0,Integer::max); // max method 2
        System.out.println("Maximum value of the list: "+max1);
        

        // 3. count total element using reduce()(without using count)
        int count = l1.stream().reduce(0,(a,b) -> a+1);
        System.out.println("Element in the List: "+count);

        //4. sum of all even numbers using reduce()
        int evenAddition = l1.stream().filter((n) -> n%2==0).reduce(0,(a,b) -> a+b);
        System.out.println("Sum of all even numbers"+ evenAddition);

        //5. to concatenate all string whose length is greater than 3
        List<String> l2 = List.of("Hello", "Ram", "World", "hii");
        String m = l2.stream().filter(n -> n.length()>3).reduce("",(a,b) -> a.concat(b));
        System.out.println("concatenate all string whose length is greater than 3: "+m );

        //6. to multiple only odd number in a list using reduce();
        int oddnum = l1.stream().filter((n)->n%2==1).reduce(1,(a,b) ->a*b);
        System.out.println("Multiple only odd number: "+oddnum);

        //7. to replace all negative numbers with 0 and find the sum of using reduce()
        List<Integer> l3 = List.of(45,12,-63,10,5,-42);
        int sum = l3.stream().map((a) -> a<0 ? 0:a).reduce(0,Integer::sum);
        System.out.println("all replace negative numbers with 0 and find the sum: "+sum);
        
        //8. to concatenate all string in a list using reduce()
        String k = l2.stream().reduce("",(a,b) -> a.concat(b));
        System.out.println("concatenate all string: "+k);

        //9. find the longest string in a list using reduce()
        String longestStr = l2.stream().reduce("",(a,b) ->a.length() > b.length() ? a:b);
        System.out.println("longest string in a list: " +longestStr);


        
    }
}
