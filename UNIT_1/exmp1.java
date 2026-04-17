/* Create a class Vehicle with:
1. instance variable speed
2. parameterized constructor
Create a class Car that:
1. calls paraent constructor using super keyword
2. adds brand variable
3. displays both values */

class Vechile{
    int speed;
    Vechile(int speed){
        this.speed = speed;
    }
    void display(){
        System.out.println(speed);
    }
}
class Car extends Vechile{
    String brand;
    Car(int speed, String brand){
        super(speed);
        this.brand = brand;
    }
}
public class exmp1 {
    public static void main(String[] args) {
        Car c = new Car(100, "BMW");
        c.display();
        System.out.println(c.brand);
    }
}
