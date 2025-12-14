package Ch12_OOP_Ex4;

public interface Library {
    void addBook(String isbn, String title, String author, int yearPublished, String category);
    void removeBook(String isbn);
    void borrowBook(String isbn, String borrowerName);
    void returnBook(String isbn);
    void displayBooks();
//    String getBookInfo(String isbn, String title, String author, int yearPublished, String category, boolean isAvailable);

}
