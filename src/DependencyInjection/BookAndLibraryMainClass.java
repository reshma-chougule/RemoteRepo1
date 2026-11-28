package DependencyInjection;

public class BookAndLibraryMainClass {

	public static void main(String[] args) {
        // Create a Book object
        Book myBook = new Book("Effective Java", "Joshua Bloch", 45.99);

        // Inject Book into Library
        Library library = new Library(myBook);

        // Display book info from Library
        library.displayBookInfo();
    }
}
