import java.util.ArrayList;

class Book {
    String title;
    String author;
    String ISBN;

    Book(String title, String author, String ISBN) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
    }

    void display() {
        System.out.println(title + " by " + author + ", ISBN: " + ISBN);
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
        System.out.println("Book added: " + b.title);
    }

    void removeBook(Book b) {
        books.remove(b);
        System.out.println("Book removed: " + b.title);
    }

    void showBooks() {
        System.out.println("Library Collection:");
        for (Book b : books) {
            b.display();
        }
    }
}

public class Main5 {
    public static void main(String[] args) {
        Library lib = new Library();
        Book b1 = new Book("Java Basics", "Debabrata", "12345");
        Book b2 = new Book("OOP Concepts", "Mallick", "67890");

        lib.addBook(b1);
        lib.addBook(b2);
        lib.showBooks();

        lib.removeBook(b1);
        lib.showBooks();
    }
}
