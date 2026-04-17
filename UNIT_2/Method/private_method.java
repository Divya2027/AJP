package UNIT_1.Method;

interface  inter4 {
    private void Checkbalance(){
        System.out.println("Checking balance");
    }
   default void deposit(){
    System.out.println("Money deposited");
    Checkbalance();
   } 
}
public class private_method implements inter4{
    public static void main(String[] args) {
        private_method p = new private_method();
        p.deposit();
    }
} 
