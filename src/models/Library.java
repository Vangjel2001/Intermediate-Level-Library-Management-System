package models;

// Necessary to use ArrayLists, Collections and Lists
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Library {

	// Model fields
	private ArrayList<LibraryItem> libraryItems;

	// Constructor
	public Library() {
		this.libraryItems = new ArrayList<LibraryItem>();
	}

	// Method to add a LibraryItem object
	public void addItem(LibraryItem i) {
		this.libraryItems.add(i);
	}

	// Calculates the average price of the library items in a Library instance
	public float averagePriceOfLibraryItems() {
		float sumOfLibraryItemPrices = 0;

		for (LibraryItem item : this.libraryItems) {
			sumOfLibraryItemPrices += item.getPrice();
		}

		float averagePriceOfLibraryItems = sumOfLibraryItemPrices / this.libraryItems.size();

		return averagePriceOfLibraryItems;
	}

	// Finds and returns a Library Item object using its title
	public LibraryItem getLibraryItemByTitle(String title) {

		LibraryItem i = null;

		for (LibraryItem item : this.libraryItems) {

			if (item.getTitle() == title) {
				i = item;
				break;
			}

		}

		return i;

	}

	// Finds and returns the most expensive Library Item object
	public LibraryItem getMostExpensiveLibraryItem() {

		float maxPrice = this.libraryItems.get(0).getPrice();

		LibraryItem libraryItemWithmaxPrice = this.libraryItems.get(0);

		for (LibraryItem item : this.libraryItems) {

			if (item == libraryItems.get(0))
				continue;

			if (item.getPrice() > maxPrice) {

				maxPrice = item.getPrice();

				libraryItemWithmaxPrice = item;

			}

		}

		return libraryItemWithmaxPrice;
	}

	// Returns a copy of the LibraryItem ArrayList attribute of the Library class
	// Prevents the changing of the LibraryItem ArrayList
	public List<LibraryItem> getLibraryItems() {
		return Collections.unmodifiableList(this.libraryItems);
	}

	// Getter method
	public int getNumberOfBooks() {
		return this.libraryItems.size();
	}

	// Returns Library information
	@Override
	public String toString() {
		String txt = "Library Items List:\n";

		for (LibraryItem i : this.libraryItems) {
			txt += i.toString();
			txt += "\n";
		}

		return txt;
	}

}
