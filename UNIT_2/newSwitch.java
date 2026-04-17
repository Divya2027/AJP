
import java.util.Scanner;
public class newSwitch {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter first number: ");
        // int a = sc.nextInt();
        // System.out.println("Enter second number: ");
        // int b = sc.nextInt();
        // System.out.print("Enter the operation you want to perform: ");
        // char op = sc.next().charAt(0);
        // int result = switch (op) {
        //     case '+' -> a + b;
        //     case '-' -> a - b;
        //     case '*' -> a * b;
        //     case '/' -> a / b;
        //     default -> 0;
        // };
        // System.out.println("Result: " + result);



        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter week name: ");
        // String day = sc.nextLine();
        // int d = switch(day){
        //     case "Monday", "friday", "sunday" -> 6;
        //     case "tuesday" -> 7;
        //     case "saturday", "thursday" -> 8;
        //     case "wednesday" -> 9;
        //     default -> 0;
        // };
        // System.out.println("Day: " + day + " Number: " + d);



        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter week name: ");
        // String day = sc.nextLine();        
        // String d = switch(day){
        //     case "monday", "tuesday", "wednesday", "thursday", "friday" -> "Weekday";
        //     case "saturday", "sunday" -> "Weekend";
        //     default -> "Invalid day";
        // };
        // System.out.println("Day: " + day + ", Type: " + d);



       /* Write a progrm  that:
        Takes months number (1 - 12)
        Use multiple lables
        Return season name (Winter, Spring, Summer, Autumn)*/  

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter month number: ");
        int month = sc.nextInt();
        String season = switch(month){
            case 12, 1, 2 -> "Winter";
            case 3, 4, 5 -> "Spring";
            case 6, 7, 8 -> "Summer";
            case 9, 10, 11 -> "Autumn";
            default -> "Invalid month number";
        }; 
        System.out.println(" Season: " + season);
    }
}
