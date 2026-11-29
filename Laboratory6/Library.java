/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 6
 * Task 6.7: Library Management System
 * Description: This program manages a collection
 * of books and allows users to borrow and return
 * books using their ISBN numbers.
 */
package Laboratory6;

public class Library {

    private Book[] books;

    // Constructor
    public Library(Book[] books) {
        this.books = books;
    }

    // Borrow book
    public void borrow(String isbn) {

        for (int i = 0; i < books.length; i++) {

            if (books[i].getIsbn().equals(isbn)) {

                if (books[i].isAvailable()) {
                    books[i].setAvailable(false);
                    System.out.println("Book borrowed successfully!");
                } else {
                    System.out.println("Sorry, this book is not available.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Return book
    public void giveBack(String isbn) {

        for (int i = 0; i < books.length; i++) {

            if (books[i].getIsbn().equals(isbn)) {

                if (!books[i].isAvailable()) {
                    books[i].setAvailable(true);
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("This book was not borrowed.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Display all books
    public void displayBooks() {

        System.out.println("\nLIBRARY BOOKS");

        for (int i = 0; i < books.length; i++) {
            System.out.println("\n" + books[i]);
        }
    }

    // Main method
    public static void main(String[] args) {

        Book book1 = new Book(
            "Things Fall Apart", "Chinua Achebe", "101"
        );

        Book book2 = new Book(
            "The River Between", "Ngugi wa Thiong'o", "102"
        );

        Book book3 = new Book(
            "Half of a Yellow Sun", "Chimamanda Adichie", "103"
        );

        Book[] bookList = {book1, book2, book3};

        Library library = new Library(bookList);

        library.displayBooks();

        System.out.println("\nBorrowing a book:");
        library.borrow("101");

        library.displayBooks();

        System.out.println("\nReturning a book:");
        library.giveBack("101");

        library.displayBooks();
    }
}