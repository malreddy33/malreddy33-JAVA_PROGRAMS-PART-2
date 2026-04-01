import java.util.*;
class Book {
    int id;
    String title;
    String author;
    boolean available = true;
    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }
    void display() {
        System.out.println(id + " | " + title + " | " + author + " | " +
                (available ? "Available" : "Not Available"));
    }
    void issue() {
        if (available) {
            available = false;
            System.out.println(title + " issued");
        } else {
            System.out.println(title + " not available");
        }
    }
    void returnBook() {
        available = true;
        System.out.println(title + " returned");
    }
}
class Member {
    String name;

    Member(String name) {
        this.name = name;
    }
    void borrow(Book b) {
        System.out.println(name + " borrowing " + b.title);
        b.issue();
    }
    void returnBook(Book b) {
        System.out.println(name + " returning " + b.title);
        b.returnBook();
    }
}
class Librarian {

    ArrayList<Book> books = new ArrayList<>();
    void addBook(Book b) {
        books.add(b);
        System.out.println("Added: " + b.title);
    }
    void showBooks() {
        System.out.println("\nLibrary Books:");
        for (Book b: books) {
            b.display();
        }
    }
}
public class Books_Homework_me {
    public static void main(String[] args) {
        Librarian lib = new Librarian();
        Book b1 = new Book(1, "Java", "James");
        Book b2 = new Book(2, "DS", "Mark");
        lib.addBook(b1);
        lib.addBook(b2);
        Member m = new Member("Mithun");
        lib.showBooks();
        m.borrow(b1);
        m.returnBook(b1);
        lib.showBooks();
    }
}