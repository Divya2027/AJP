// Method reference used with instance method

@FunctionalInterface

// interface int1{
//     void show();
// }
// interface int2{
//     int cal(String str);
//     // String cal(String str);
// }
// class Demo{
//     public void display(){
//         System.out.println("reference to instance method");
//     }
// }
// public class methodRefInstance {
//     public static void main(String[] args) {
//         Demo d= new Demo();
//         int1 i1=d::display;
//         i1.show();
//         int2 i2=String::length;
//         // int2 i2=String::toUpperCase;
//         System.out.println(i2.cal("divya"));
//     }
// }

// Refernce to a constructor

interface int3{
    Student get();
}

class Student{
    Student(){
        System.out.println("Constructor reference");
    }
}
public class methodRefInstance {
    public static void main(String[] args) {
        int3 i3 = Student::new;
        i3.get();
    }
}
