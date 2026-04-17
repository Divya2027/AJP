

sealed class Vehicle permits Car, Bike{
    public void start(){
        System.out.println("Vehicle is starting");
    }
}
final class Car extends Vehicle{
    public void run(){
        System.out.println("Car is running");
    }
}
sealed class Bike extends Vehicle permits Scooter{
    public void run(){
        System.out.println("Bike is running");
    }
}
final class Scooter extends Bike{
    
}

public class sealedclass {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.start();
        // Vehicle c = new Car();
        Car c = new Car();
        // c.start();
        c.run();
        // Vehicle b = new Bike();
        Bike b= new Bike();
        // b.start(); 
        b.run();

    }
}
