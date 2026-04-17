//write a java program using a lambda expression to chck whether a number lies bwtween two given numbers.

interface CheckNumber {
    boolean check(int a, int b, int c);
}

public class examp3 {
    public static void main(String[] args) {

        // Lambda expression
        CheckNumber isBetween = (a, b, c) -> (a> b && a < c);
            System.out.println(6, 7, 9);

        // int num1 = 35;
        // int num2 = 10;
        // int num3 = 40;

        // if (isBetween.check(num1, num2, num3)) {
        //     System.out.println(num1 + " lies between " + num2 + " and " + num3);
        // } else {
        //     System.out.println(num1 + " does not lie between " + num2 + " and " + num3);
        // }
    }
}
// public class examp3 {
    
// }
