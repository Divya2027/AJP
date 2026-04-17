
interface i1{
    public void calculateArea(int r);
}
class circle implements i1{
    public void calculateArea(int r){
        double area = 3.14 * r * r;
        System.out.println("Area of Circle: " + area);
    }
}
public class interface1 {
    public static void main(String[] args) {
        circle c = new circle();
        c.calculateArea(9);
    }
}
