package UNIT_1.Method;
import java.util.*;
import java.util.ArrayList;

import java.util.List;

public class forEachMethod {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();
        l.add(23);
        l.add(45);
        l.add(67);  
        l.add(89);
        l.add(12);

        // l.forEach(i -> System.out.println(i));
        // l.forEach(System.out::println);
        l.forEach(i -> {
            if(i%2==0){
                System.out.println(i);
            }
        });
    }
}
