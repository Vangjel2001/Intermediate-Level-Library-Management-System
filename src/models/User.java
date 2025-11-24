package models;

// Necessary to use ArrayLists, Collections, Lists
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class User implements LibraryActions {

	// Model fields
	private int userId;
	private String userName;
	private String userPassword;
	private String userEmail;
	private List<LibraryItem> borrowedItems;

	// To create an object in java and add it to the database
	public User(String userName, String userPassword, String userEmail) {
		this(0, userName, userPassword, userEmail);
	}

	// 2 Constructors to get an object from the database and display it in java
	public User(int userId, String userName, String userPassword, String userEmail) {
		this(userId, userName, userPassword, userEmail, null);
	}

	public User(int userId, String userName, String userPassword, String userEmail,
			ArrayList<LibraryItem> borrowedItems) {
		this.setUserId(userId);
		this.setUserName(userName);
		this.setUserPassword(userPassword);
		this.setUserEmail(userEmail);
		this.borrowedItems = borrowedItems;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		if (userId >= 0) {
			this.userId = userId;
		} else {
			throw new IllegalArgumentException(
					"Invalid User ID format. User ID should be an integer greater or equal to 0.");
		}
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		if (userName.trim().length() >= 2 && userName.trim().length() <= 25) {
			this.userName = userName;
		} else {
			throw new IllegalArgumentException(
					"Invalid Username format. Username should be a string with between 2 and 25 characters.");
		}
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		if (userPassword.trim().length() >= 4 && userPassword.trim().length() <= 25) {
			this.userPassword = userPassword;
		} else {
			throw new IllegalArgumentException(
					"Invalid User Password format. User Password should be a string with between 4 and 25 characters.");
		}
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		userEmail = userEmail.trim();

		if (userEmail.length() >= 5 && userEmail.contains("@") && userEmail.contains(".")) {
			this.userEmail = userEmail;
		} else if (!(userEmail.length() >= 5)) {
			throw new IllegalArgumentException(
					"Invalid User Email format. User Email should have more than 4 characters.");
		} else if (!(userEmail.length() <= 25)) {
			throw new IllegalArgumentException(
					"Invalid User Email format. User Email should have less than 26 characters.");
		} else if (!userEmail.contains("@")) {
			throw new IllegalArgumentException(
					"Invalid User Email format. User Email should contain an '@' symbol.");
		} else if (!userEmail.contains(".")) {
			throw new IllegalArgumentException(
					"Invalid User Email format. User Email should contain a '.' symbol.");
		}
	}

	// Returns a copy of the borrowedItems List attribute of the User class
	// Prevents the changing of the LibraryItem objects List
	public List<LibraryItem> getBorrowedItems() {
		return Collections.unmodifiableList(this.borrowedItems);
	}

	// Adds a LibraryItem to the List if it is not already there
	public void borrowItem(LibraryItem item) throws LibraryItemNotAvailableException {
		// Throw an Exception if it is there
		if (this.borrowedItems.contains(item))
			throw new LibraryItemNotAvailableException("This library item is already borrowed.");
		else if (this.borrowedItems.size() == 5) {
			throw new LibraryItemNotAvailableException(
					"Sorry, but due to the fact that this Library has recently been opened and has low stock, no user is allowed to borrow more than 5 items without returning one first. Because of this inconvenience, when our library gets more stock you will be rewarded with a free gift!");
		} else
			this.borrowedItems.add(item);
	}

	// Removes a LibraryItem from the List if it is there
	public void returnItem(LibraryItem item) {
		if (this.borrowedItems.contains(item)) {
			this.borrowedItems.remove(item);
		} else
			return;
	}

	protected void emptyBorrowedItems() {
		this.borrowedItems = null;
	}

	public String borrowedItemsToString() {
		String txt = "";

		if (this.borrowedItems != null) {
			for (LibraryItem libraryItem : this.borrowedItems) {
				txt += libraryItem.toString() + "\n";
			}
		} else {
			txt = "\nThe user does not have any borrowed items." + "\n";
		}

		return txt;
	}

	@Override
	public String toString() {
		return "User ID: " + this.getUserId() + ", Username: " + this.getUserName() + ", User Password: "
				+ this.getUserPassword() + ", User Email: "
				+ this.getUserEmail() + ", Borrowed Items:\n" + this.borrowedItemsToString();
	}

}
