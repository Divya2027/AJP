package UNIT_1.Method;

interface inter3{
    static int add(int a, int b){
        return a+b;
    }
}

public class staticMed implements inter3{
    public void def2(){
        System.out.println("Default method interface 3");
    }


    public static void main(String[] args) {
        System.out.println(inter3.add(2,4));
    }
}

