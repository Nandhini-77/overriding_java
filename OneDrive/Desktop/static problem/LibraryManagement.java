class Book {

    String ISBN;
    String title;
    String author;

    static int totalBooks = 0;

    // Static block
    static {
        System.out.println("Library Management System is Ready!");
    }

    Book(String isbn, String t, String a) {
        ISBN = isbn;
        title = t;
        author = a;

        totalBooks++;
    }

    void displayDetails() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("-------------------------");
    }

    static void displayTotalBooks() {
        System.out.println("Total Books: " + totalBooks);
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        Book b1 = new Book("ISBN101", "Java Programming", "James");
        Book b2 = new Book("ISBN102", "Python Basics", "Guido");
        Book b3 = new Book("ISBN103", "Database Systems", "Navathe");

        System.out.println("\nLIBRARY BOOK DETAILS");
        System.out.println("====================");

        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();

        Book.displayTotalBooks();
    }
}