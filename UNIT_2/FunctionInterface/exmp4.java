//use a lambda to check if a number is divisible by 3.

@FunctionalInterface
interface DivisibleByThree{
    boolean Divisible(int num);
}

public class exmp4 {
    public static void main(String[] args) {
        DivisibleByThree dbt = (num) -> num % 3 == 0;
        System.out.println("Is 15 divisible by 3: " + dbt.Divisible(15));
        System.out.println("Is 16 divisible by 3: " + dbt.Divisible(16));
    }
}