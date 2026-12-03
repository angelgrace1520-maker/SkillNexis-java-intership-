class Book {
    private String name;
    boolean available = true;

    Book(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

abstract class User {
    String name;

    User(String name) {
        this.name = name;
    }

    abstract void display();
}

class StudentUser extends User {
    StudentUser(String name) {
        super(name);
    }

    void display() {
        System.out.println("User: " + name);
    }
}

class Library {
    Book b;

    void addBook(Book book) {
        b = book;
        System.out.println("Book Added: " + b.getName());
    }

    void borrowBook() {
        if (b != null && b.available) {
            b.available = false;
            System.out.println("Book Borrowed");
        } else {
            System.out.println("Book Not Available");
        }
    }

    void returnBook() {
        if (b != null && !b.available) {
            b.available = true;
            System.out.println("Book Returned");
        } else {
            System.out.println("Book Was Not Borrowed");
        }
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Library l = new Library();

        StudentUser u = new StudentUser("Angel");
        Book b = new Book("Java Programming");

        u.display();

        l.addBook(b);
        l.borrowBook();
        l.returnBook();
    }
}