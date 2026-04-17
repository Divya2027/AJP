//
import java.util.*;
import java.util.stream.*;

class Student{
    int id;
    String name;
    Student(int id, String name){
        this.id=id;
        this.name=name;
    }
}

public class example1 {
    public static void main(String[] args) {
        List<Student> std = Arrays.asList(
            new Student(1,"xyz"),
            new Student(2,"you"),
            new Student(3,"asd")

        );
        List<String> names = std.stream()
                                .map(s->s.name)
                                .collect(Collectors.toList());
        System.out.println(names);

        
    }
}
