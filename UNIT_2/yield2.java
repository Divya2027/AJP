import java.util.*;
public class yield2 {
    public static void main(String[] args) {
        String month = "january";
        String season = switch(month){
            case "november", "december", "january", "february" -> {
            System.out.println("greeting of the day");
            yield month + "is winter.";
            }
            case "june", "july" -> {
            System.out.println("greeting of the day");
            yield "summer";
            }
            default -> {
            yield "invalid month";
            }
        };
        
    }
}
