/* Create class Book
   Add 3 constructors
      1. Default constructor
      2. One Parameterized constructor (title)
      3. two Parameterized constructor (title, price)
   Use this() to chain constructors
   Display values
    */

class Book{
    String title;
    int price;
    Book(){
        this("JAVA");
        System.out.println("this is deafault constructor");
    }
    Book(String title){
        this(title ,10);
        System.out.println("this is one parameterized constructor");
    }
    Book(String title, int price){
        this.title = title;
        this.price = price;
        System.out.println("this is two parameterized constructor");
    }
}
public class examp2 {
    public static void main(String[] args) {
        Book b = new Book();
        System.out.println("Title: " + b.title + ", Price: " + b.price);
    }
}
