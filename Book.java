public class Book {
    String title, author;
    double price;
    static String publisher = "XYZ Publications";

    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    void display() {
        System.out.println("Title: " + title + ", Author: " + author + ", Price: " + price + ", Publisher: " + publisher);
    }
    Book(){

    }

    public static void main(String[] args) {
        //object crate
        //consturctor 
        //parameter construcotor
        //use to initilize the variable
        Book b1 = new Book("Java Basics", "James Gosling", 500);
        Book b2 = new Book();
        b1.display();
    }
}
