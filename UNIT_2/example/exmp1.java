// Write a java program using a lambda expression to compare two integers and return the greater bo.
@FunctionalInterface

interface greaterNumber{
    int num(int a, int b);
}
public class exmp1 {
    public static void main(String[] args) {
        Greater GN = (a,b) -> {
            (a>b) ? a : b;
        }
        System.out.println();
    }
}
