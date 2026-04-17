package FunctionInterface;
@FunctionalInterface

// interface Add{
// int addition(int a, int b);

// interface ZeroParameter{
//     // void display();
//     public String display();
// }

interface OneParameter{
    public int display(int a);
    
}

public class lambda1{
    public static void main(String[] args) {

// Lambda expression to implement the addition method
        // Add add = (a,b)-> a+b;
        // int result = add.addition(10, 20);
        // System.out.println("The addition is: " + result);

// Lambda expression with Zero parameter
        // ZeroParameter zp = () -> {
        // System.out.println("Hello ");
        // System.out.println("World");
        // };

        // zp.display();

        // ZeroParameter zp2 =() -> "hello ";
        // ZeroParameter zp3 =() -> { return "world"; };   // return statement
        // String str1 = zp2.display();
        // System.out.println(str1);
        // String str2 = zp3.display();
        // System.out.println(str2);

// Lambda expression with one parameter
        OneParameter op = (a) -> a*a;
        System.out.println("Square is: " + op.display(8));

// Lambda expression with multiple parameter
// Lambda expression with return statement
        } 
    }
