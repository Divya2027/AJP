import java.util.Arrays;
import java.util.List;
import java.util.stream.*;

public class Example4 {
    
static class Student1{
    int id;
    String name;
    int marks;
    Student1(int id, String name, int marks){
        this.id=id;
        this.name=name;
        this.marks = marks;
    }
}
    public static void main(String[] args) {
        List<Student1> l1 = Arrays.asList(
            new Student1(1,"xyz",29),
            new Student1(2,"you", 70),
            new Student1(3,"asd", 90)

        );
        //1. Find out list of pass and fail students in given list those marks is more than 60%.
        List<String> passList = l1.stream().filter(s -> s.marks > 60).map(x -> x.name).collect(Collectors.toList());
        System.out.println("Pass List: "+passList);
        List<String> failList = l1.stream().filter(s -> s.marks<= 60).map(x -> x.name).collect(Collectors.toList());
        System.out.println("Fail List: "+failList);

        //2. write a Java Program to count how many numbers in a list are greater than 50 using filter() and count()
        List<Integer> l2 = List.of(31,-5,62,-1,7,96);
        long count = l2.stream().filter(x -> x>50).count();
        System.out.println(count);

        //3.
        List<Integer> l3 = l2.stream().filter(x -> x%2 == 0).map(x-> x*x).toList();
        System.err.println(l3);

        // 4.
        int sum= l2.stream().filter(x -> x%2 == 1).map(x -> x*2).reduce(0,(a,b) -> a+b);
        System.out.println(sum);

        //5.
        List<String> l4 = List.of("Hello","Apple","Java","World");
        List<String> l5 = l4.stream().filter(s -> s.startsWith("A")).limit(3).collect(Collectors.toList());
        System.out.println(l5);

        //6.
        
        
    }
}
