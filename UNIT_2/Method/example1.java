// use ForEach() to print string with exclamation marks appended. 

import java.util.*;

public class example1 {
    public static void main(String[] args) {
        List<Integer> l2 = new ArrayList<>();
        l2.add(23);
        l2.add(45);
        l2.add(67);  
        l2.add(89);
        l2.add(12);

        l2.forEach(s -> System.out.println(s+ "!"));
        

    }
    
}
