package Ch12_OOP_Ex4;

public class Test {
    public static void main(String[] args) {
        Library library = new RuppLibrary();
        library.addBook("12345", "Java Programming", "Yean", 2020, "Programming");
        library.addBook("67890", "Data Structures", "Reach", 2018, "Computer Science");
        library.addBook("34567", "Python Programming", "Lay", 2010, "Programming");
        library.addBook("12390", "Data Structures II", "Theng", 2025, "Computer Science");
        library.borrowBook("12345", "Lisa");
        library.borrowBook("34567", "Lisa");
        library.returnBook("12345");
        library.removeBook("67890");
        library.displayBooks();

    }
}