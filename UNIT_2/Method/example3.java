//use forEach() to print string that start with the letter "A"


public class example3 {
    public static void main(String[] args) {
        List<String> l4 = new ArrayList<>();
        l4.add("Apple");
        l4.add("Banana");
        l4.add("Grapes");
        l4.add("Orange");

        l4.forEach(s -> {
            if(s.startsWith("A")) {
                System.out.println(s);
            }
        });
    }
}