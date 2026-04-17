// Write a lambda expression to find the maximum of two numbers.

@FunctionalInterface
interface MaxOperation{
    int Max(int a, int b);
}
public class exmp2 {
    public static void main(String[] args) {
        MaxOperation max = (a,b) -> {
            if(a>b) return a;
            else return b;
        };
        int output = max.Max(10, 20);
        System.out.println("Maximum number is: " + output);;
    }
}
