package models;

// Book model which inherits properties from the Library Item model
public class Book extends LibraryItem {

	// Model fields
	private String author;
	private String genre;
	private String ISBN;

	// Constructors
	// To create an object in java and add it to the database
	public Book(String title, int releaseYear, float price, boolean isAvailable,
			String author, String genre,
			String ISBN) {
		this(0, title, releaseYear, price, isAvailable, 0, author, genre, ISBN);
	}

	public Book(int id, String title, int releaseYear, float price, boolean isAvailable, String author,
			String genre, String ISBN) {
		this(id, title, releaseYear, price, isAvailable, 0, author, genre, ISBN);
	}

	// To get an object from the database and display it in java
	public Book(int id, String title, int releaseYear, float price, boolean isAvailable, int userId, String author,
			String genre,
			String ISBN) {
		super(id, title, releaseYear, price, isAvailable, userId);
		this.setAuthor(author);
		this.setGenre(genre);
		this.setISBN(ISBN);
	}

	// Getters
	public String getAuthor() {
		return author;
	}

	public String getGenre() {
		return genre;
	}

	// Getter for ISBN
	public String getISBN() {
		return this.ISBN;
	}

	// Setters
	public void setAuthor(String author) {
		if (author.trim().length() >= 2 && author.trim().length() <= 25) {
			this.author = author;
		} else {
			throw new IllegalArgumentException(
					"Invalid Book Author format. Book Author should be a string with between 2 and 25 characters.");
		}
	}

	public void setGenre(String genre) {
		if (genre.trim().length() >= 2 && genre.trim().length() <= 25) {
			this.genre = genre;
		} else {
			throw new IllegalArgumentException(
					"Invalid Book Genre format. Book Genre should be a string with between 2 and 25 characters.");
		}
	}

	// Method to set ISBN with validation
	public void setISBN(String ISBN) {
		if (isValidISBN(ISBN)) {
			this.ISBN = ISBN;
		} else {
			throw new IllegalArgumentException("Invalid Book ISBN format");
		}
	}

	// Validation method for ISBN
	private boolean isValidISBN(String ISBN) {
		if (ISBN.trim().length() == 13) {
			return true;
		} else if (ISBN.trim().length() == 17) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public String toString() {
		return super.toString() + ", Author: " + this.getAuthor() + ", Genre: " + this.getGenre() + ", ISBN: "
				+ this.getISBN();
	}
}
