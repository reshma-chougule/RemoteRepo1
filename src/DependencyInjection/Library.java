package DependencyInjection;

//Library.java
public class Library {
 private Book book;  // Dependency

 // Constructor injection
 public Library(Book book) {
     this.book = book;
 }

 // Display book info using the injected Book object
 public void displayBookInfo() {
     System.out.println("Book Title: " + book.getTitle());
     System.out.println("Author: " + book.getAuthor());
     System.out.println("Price: $" + book.getPrice());
 }
}
