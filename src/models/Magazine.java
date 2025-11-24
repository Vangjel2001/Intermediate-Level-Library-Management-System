package models;

// Magazine model which inherits properties from the Library Item model
public class Magazine extends LibraryItem {

	// Model fields
	private String issueNumber;

	// To create an object in java and add it to the database
	public Magazine(String title, int releaseYear, float price, boolean isAvailable, String issueNumber) {
		this(0, title, releaseYear, price, isAvailable, 0, issueNumber);
	}

	public Magazine(int id, String title, int releaseYear, float price, boolean isAvailable, String issueNumber) {
		this(id, title, releaseYear, price, isAvailable, 0, issueNumber);
	}

	// To get an object from the database and display it in java
	public Magazine(int id, String title, int releaseYear, float price, boolean isAvailable, int userId,
			String issueNumber) {
		super(id, title, releaseYear, price, isAvailable, userId);
		this.setIssueNumber(issueNumber);
	}

	public String getIssueNumber() {
		return issueNumber;
	}

	public void setIssueNumber(String issueNumber) {
		if (issueNumber.trim().length() >= 1 && issueNumber.trim().length() <= 25) {
			this.issueNumber = issueNumber;
		} else {
			throw new IllegalArgumentException(
					"Invalid Magazine Issue Number format. Magazine Issue Number should be a string/number with 1 or more characters/digits.");
		}
	}

	@Override
	public String toString() {
		return super.toString() + ", Issue Number: " + this.getIssueNumber();
	}

}
