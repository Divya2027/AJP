package UNIT_1.localVariableTypeInterface;

class Test2{
    Test2(){
        var x=23;
        System.out.println("Constuctor value:" + x);
    }
    void check(){
        var s = "Hello";
        // return s;
        System.out.println(s);
    }
}

public class var1 {
    public static void main(String[] args) {
        Test2 t = new Test2();
        t.check();

        for(var i=0; i<=5; i++){
            System.out.println(i);
        }
        // Text blocks 
        String s1 = """
                11/2,
                KIET, muradnager
                Ghaziabad
                """;
                System.out.println(s1);
    }
}
