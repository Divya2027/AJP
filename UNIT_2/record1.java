
record Student(int id, String name){
    public void show(){
        System.out.println("inside record");
    }
}
public class record1 {
    public static void main(String[] args) {
        Student s1 = new Student(1, "ram");
        System.out.println(s1.id() + s1.name());
        s1.show();
        Student s2 = new Student(2, "abc");
        System.out.println(s2.id() + s2.name());
    }
}
