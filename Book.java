
public class Book {

    int bookId;
    String bookName;
    String author;
    double price;

    Book(int id, String name, String author, double price) {

        bookId = id;
        bookName = name;
        this.author = author;
        this.price = price;
    }

    void display() {

        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("--------------------");
    }

    String toFile() {

        return bookId + "," + bookName + "," + author + "," + price;
    }
}
