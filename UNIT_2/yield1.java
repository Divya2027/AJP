/* write a java program that:
takes traffic signal color as input("RED", "YELLOW", "GREEN")
Uses switch expression.
Each case must:
    print a message describing the signal.
    then return the appropriate action using yield.
Return one of the following actions: "STOP", "WAIT", "GO"
If the input is invvalid print an error message and return "INVALID SIGNAL"
*/

import java.util.Scanner;


public class yield1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter traffic signal color (RED, YELLOW, GREEN): ");
        String signal = sc.nextLine().toUpperCase();
        String action = switch(signal){ 
            case"RED" -> {
                System.out.println("The signal is red. You must stop.");
                yield "STOP";
            }
            case "YELLOW" -> {
                System.out.println("The signal is yellow. You must wait.");
                yield "WAIT";
            }
            case "GREEN" -> {
                System.out.println("The signal is green. You may go.");
                yield "GO";
            }
            default -> {
                System.out.println("Invalid signal color.");
                yield "INVALID SIGNAL";
            }
        };
        System.out.println("Action: " + action);    
    }
}
