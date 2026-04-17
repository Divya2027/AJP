

// @FunctionalInterface
// interface Calculator{
//     int calculator(int x, int y);
// }
// public class lambda2 {
//     public static void main(String[] args) {
        
//         Calculator add = (a,b) -> a+b;
//         Calculator sub = (a,b) -> a-b;
//         Calculator mul = (a,b) -> a*b;
//         Calculator div = (a,b) -> a/b;

//         System.out.println("Additon: " +add.calculator(10,5));
//         System.out.println("Subtraction: " +sub.calculator(10,5));
//         System.out.println("Multiplication: " +mul.calculator(10,5));
//         System.out.println("Division: " +div.calculator(10,5));
//     }
// }

@FunctionalInterface
interface Operation {
int calculate(int a, int b);
}
public class Test {
public static void main(String[] args) {
Operation add = (a, b) -> {
System.out.println("Addition: ");
return a + b; };
System.out.println(add.calculate(6, 3));
}
}
