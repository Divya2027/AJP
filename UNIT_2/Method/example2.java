// given a list<string> use forEach() to print all the strings in uppercase.

public class example2 {
    public static void main(String[] args) {
        List<String> l3 = new ArrayList<>();
        l3.add("hello");
        l3.add("world");
        l3.add("java");
        l3.add("programming");

        l3.forEach(s -> System.out.println(s.toUpperCase()));
    }
}