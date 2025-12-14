package Ch12_OOP_Ex4;

import java.util.ArrayList;
import java.util.List;

public class RuppLibrary implements Library{
    private List<String> books = new ArrayList<>();
    private List<String> borrowedBooks = new ArrayList<>();


    @Override
    public void addBook(String isbn, String title, String author, int yearPublished, String category) {
        if (!books.contains(isbn)) {
            books.add(isbn);
            System.out.println("Book with ISBN " + isbn + " added to the library.");
        } else {
            System.out.println("Book with ISBN " + isbn + " already exists in the library.");
        }

    }

    @Override
    public void removeBook(String isbn) {
        if (books.remove(isbn)) {
            System.out.println("Book with ISBN " + isbn + " removed from the library.");
        } else {
            System.out.println("Book with ISBN " + isbn + " not found in the library.");
        }

    }

    @Override
    public void borrowBook(String isbn, String borrowerName) {
        if (books.contains(isbn)) {
            books.remove(isbn);
            borrowedBooks.add(isbn);
            System.out.println("Book with ISBN " + isbn + " borrowed by " + borrowerName + ".");
        } else {
            System.out.println("Book with ISBN " + isbn + " is not available for borrowing.");
        }

    }

    @Override
    public void returnBook(String isbn) {
        if (borrowedBooks.remove(isbn)) {
            books.add(isbn);
            System.out.println("Book with ISBN " + isbn + " returned to the library.");
        } else {
            System.out.println("Book with ISBN " + isbn + " was not borrowed from the library.");
        }

    }

    @Override
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
        } else {
            System.out.println("Available books in the library:");
            for (String isbn : books) {
                System.out.println("ISBN: " + isbn);
            }
        }
    }

//    @Override
//    public String getBookInfo(String isbn, String title, String author, int yearPublished, String category, boolean isAvailable) {
//        return "Book Info: ISBN: " + isbn + ", Title: " + title + ", Author: " + author +
//                ", Year Published: " + yearPublished + ", Category: " + category +
//                ", Available: " + (isAvailable ? "Yes" : "No");
//    }
}
