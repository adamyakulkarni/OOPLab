class Book {
    int bookId;
    String title;
    String author;
    double price;
    static int totalBooks = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    void displayBook() {
        System.out.println("ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    boolean search(int id) {
        return this.bookId == id;
    }
    boolean search(String title) {
        return this.title.equalsIgnoreCase(title);
    }
    Book costlierBook(Book other) {
        return (this.price >= other.price) ? this : other;
    }
    static void displayTotalBooks() {
        System.out.println("Total books created: " + totalBooks);
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Harry Potter", "J.K. Rowling", 550.0);
        Book b2 = new Book(102, "Lord of the Rings", "R.R. Tolkein", 720.0);
        Book b3 = new Book(103, "1984", "George Orwell", 480.0);

        Book[] books = {b1, b2, b3};

        System.out.println("All books:");
        for (Book b : books) {
            b.displayBook();
        }

        System.out.println();
        Book.displayTotalBooks();

        System.out.println("\nSearch by ID");
        for (Book b : books) {
            if (b.search(102)) {
                b.displayBook();
            }
        }

        System.out.println("\nSearch by Title");
        for (Book b : books) {
            if (b.search("Lord of the Rings")) {
                b.displayBook();
            }
        }

        System.out.println("\nCostlier Book: Book 1 vs Book 2");
        Book pricier = b1.costlierBook(b2);
        pricier.displayBook();
    }
}
