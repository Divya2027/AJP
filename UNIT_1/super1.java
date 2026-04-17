// constuctor chaining using super keyword
// constuctor chaining using this keyword

/* final keyword with variable, method and class
final class cannot be inherited to any other class
final method cannot be overridden by any subclass
final variable cannot be changed once it is initialized */

class A{
    int x = 10;
    A(){
        // this(5);
        System.out.println("this is parent class constructor");
    }
    A(int x){
        this();
        System.out.println("this is parent class constructor with parameterized ");
    }
    // void show(){
    //     System.out.println("parent class A");
    // }
}
class B extends A{
    int y = 39;
    B(){
        super(); // super keyword with constructor
        System.out.println("this is child class constructor");
    }
    void display(){
        // super.show(); // super keyword with method
        System.out.println(super.x); // super keyword with variable
        System.out.println("child class B");
    }
}
// class C extends B{
class C extends A{
    void check(){
        System.out.println("child class C");
    }
}

public class super1 {
    public static void main(String[] args) {
        // B b = new B();
        // b.display();
       
        A a = new A();
        
    }
}
