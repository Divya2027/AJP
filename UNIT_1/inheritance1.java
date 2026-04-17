class A{
    void show(){
        System.out.println("parent class A");
    }
}
class B extends A{
    void display(){
        System.out.println("child class B");
    }
}
// class C extends B{
class C extends A{
    void check(){
        System.out.println("child class C");
    }
}
public class inheritance1 {
    public static void main(String[] args) {
        // B b = new B();
        
        // b.show();
        // b.display();
        C c = new C();
        c.check();
        c.show();
        // c.display();
    }
}
