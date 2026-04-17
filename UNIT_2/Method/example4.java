// given a list of name, use forEach() to print
//"Hello<name>" for each name

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class example4 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Apple");
        names.add("Banana");
        names.add("Grapes");
        names.add("Orange");
        names.forEach(name -> System.out.println("Hello " + name));
    }
}
