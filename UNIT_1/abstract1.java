abstract class Shape{
    abstract public void calculateArea(int x, int y);
}
class Rectangle extends Shape{
    public void calculateArea(int l, int b){
        int area = l * b;
        System.out.println("Area of Rectangle: " + area);
       
    }
}

public class abstract1{
    public static void main(String[] args) {
        Shape s = new Rectangle();
        s.calculateArea(2,3);

    }
}
