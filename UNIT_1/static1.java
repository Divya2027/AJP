class Student1{
    int id;
    String name;
    static String college="KIET";
    static{
        System.out.println("this is static block");
    }
    
    Student1(int id, String name){
        this.id=id;
        this.name=name;
    }
    void display(){
        System.out.println("id "+id+" name "+name+" college "+college);
    }
}

public class static1 {
    
    public static void main(String[] args) {
        Student1 s1=new Student1(01, "Divya");
        s1.display();
        s1.college="KIET deemed to be university";
        Student1 s2=new Student1(02, "Hello");
        s2.display();
        s1.display();
        System.out.println(Student1.college);
    }
}
