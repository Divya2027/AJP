
class Test{
    public int sum(int a, int b){
        System.out.println("Parent class sum method");
        return a+b;
    }
    // public int sum(int a, int b, int c){
    // public String sum(String a, String b){
    //     return a+b;
    // }
}
    class child extends Test{
        public int sum(int a, int b){
            System.out.println("Child class sum method");
            return a*b;
        }
    }


public class polymorphim1 {
    public static void main(String[] args) {
        // Test t = new Test();
        // System.out.println(t.sum(2,3));
        // // System.out.println(t.sum(2,3));
        // System.out.println(t.sum("Hello ", "World!"));

        child c = new child();
        // Test c = new child();
        System.out.println(c.sum(2,3));
    }
}
