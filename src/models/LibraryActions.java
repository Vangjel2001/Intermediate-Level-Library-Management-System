package models;

// Interface that defines a contract for borrowing and returning library items
public interface LibraryActions {

	public void borrowItem(LibraryItem item) throws LibraryItemNotAvailableException;

	public void returnItem(LibraryItem item);

}
