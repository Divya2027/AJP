
interface inter1{
    // void show();
    default void def1(){
        System.out.println("Default method inside interface1");
    }  
}
interface inter2{
    // void show();
    default void def1(){
        System.out.println("Default method inside interface2");
    }  
}

 
public class defaultMed implements inter1,inter2{
    public void def1(){
        inter1.super.def1();
        inter2.super.def1();
    }
    public static void main(String[] args) {
        defaultMed d = new defaultMed();
        d.def1(); // calling default method
    }
} 
