// use a lambda expression to join two strings.

@FunctionalInterface
interface StringJoiner{
    String join(String str1, String str2);
}

public class exmp3 {
    public static void main(String[] args) {
        StringJoiner sj = (str1, str2) -> str1 + " " +str2;
        String out = sj.join("Hello", "World");
        System.out.println("Joined String: " + out);
    }
    
}

// example 5
// example 6
// example 7
