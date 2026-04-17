import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Emp{
    String name;
    int salary;
    Emp(String name, int salary){
        this.name=name;
        this.salary=salary;
    }
}
public class example2 {
    public static void main(String[] args) {
        List<Emp> em = Arrays.asList(
            new Emp("xyz", 25000),
            new Emp("abc", 70000),
            new Emp("lmn", 65000),
            new Emp("pqr", 15000)
        );
        List<String> names = em.stream()
                              .filter(s-> s.salary>=60000)
                              .map(s->s.name.toUpperCase())
                              .collect(Collectors.toList());
        System.out.println(names);
    }
}
