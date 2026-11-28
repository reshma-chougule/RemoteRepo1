package ClassPractice;

//Create a class Library that depends on a Book object.

//The Library constructor takes a Book object as a parameter (this is an example of dependency injection).

//Display the information of the book within the library class using the passed Book object.

class Library {
	
	Library(Book book)
	{
		
	}
}
class Book{
	
	String b;
	public Book(String b) {
		this.b=b;
	}
	public static void main(String[] args) {
		Book book=new Book("book1");
		
	}
}
