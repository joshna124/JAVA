class Book {

    // Fields
    String title;
    String author;
    double price;

    // 1. Default Constructor
    Book() {
        title = "jyoshna";
        author = "new 2027";
        price = 100;
    }

    // 2. Parameterized Constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // 3. Overloaded Constructor
    Book(String t, String a) {
        title = t;
        author = a;
        price = 500.0;
    }

    // Display method
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("----------------");
    }
}

// Driver Class
public class Main {
    public static void main(String[] args) {

        // Calling default constructor
        Book b1 = new Book();

        // Calling parameterized constructor
        Book b2 = new Book("Java", "James", 600);

        // Calling overloaded constructor
        Book b3 = new Book("Python", "Guido");

        // Displaying objects
        b1.display();
        b2.display();
        b3.display();
    }
}