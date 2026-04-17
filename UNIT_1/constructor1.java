

class Student {
    int id;
    String name;
    //--------Default con. ---------
    // Student(){
    //     System.out.println("No-agr constructor");\
    //     id=21;
    // }
    //------------parameterized con. ----------------
    Student(int i, String name){
        id=i;
        this.name=name;
        System.out.println(id+" "+ name);
        
    }
    //------------copy cons. -------------
    Student(Student s){
        this.id=s.id;
        this.name=s.name;
        System.out.println("Copy value = "+id + " "+ name);
    }
}
public class constructor1 {
    public static void main(String[] args) {
        // Student s1=new Student();
        // System.out.println(s1.id);

        Student s2=new Student(01, "Divya");
        // Student s3=new Student(02, "Hello");

        Student s3=new Student(s2);
    }
}
