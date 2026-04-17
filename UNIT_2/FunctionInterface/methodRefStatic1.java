// Method reference used with Static method

@FunctionalInterface
interface int1{
    void show();
}

class Demo{
    //public static void display(){
    public void display(){
        System.out.println("Reference to static method");
    }
}
public class methodRefStatic1 {
    public static void main(String[] args) {
        //int1 obj = Demo::display;
        int1 obj = new Demo()::display;
        obj.show();
    }
}

// 3. Reference to an instance method of an arbitrary object
