class Animal{
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks");
    }
}

public class poly2 {
    public static void main(String[] args) {
        Animal a = new Dog(); // upcasting
        a.sound();   // Dynamic method dispatch, calls Dog's sound method
    }
}
/* Dynamic Method Dispatch (Runtime Polymorphism):
A mechanism where a call to an overridden method is resolved at runtime rather than compile-time.
It allows a subclass to provide a specific implementation of a method that is already defined in its superclass.
It is essential for implementing runtime polymorphism. */
