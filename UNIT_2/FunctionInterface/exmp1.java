//Write a lambda expression to implement the MathOperation functional interface that takes returns 
// the square of a given integer.


@FunctionalInterface

interface Operation{
    int ope(int x);
} 

public class exmp1 {
    public static void main(String[] args) {
        Operation op =(x) -> {return x*x;};
        int res = op.ope(5);
        System.out.println("Result is: " + res);
    }
}
