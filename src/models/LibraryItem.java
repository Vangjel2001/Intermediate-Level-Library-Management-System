package models;

// Library Item Model
public abstract class LibraryItem {

	// Class fields
	private int libraryItemId;
	private String title;
	private int releaseYear;
	private float price;
	private boolean isAvailable;
	private int userId;

	public LibraryItem(int id, String title, int releaseYear, float price, boolean isAvailable, int userId) {
		this.setLibraryItemId(id);
		this.setTitle(title);
		this.setReleaseYear(releaseYear);
		this.setPrice(price);
		this.setAvailabilityStatus(isAvailable);
		this.setUserId(userId);
	}

	// Getters
	public int getLibraryItemId() {
		return libraryItemId;
	}

	public String getTitle() {
		return title;
	}

	public int getReleaseYear() {
		return releaseYear;
	}

	public float getPrice() {
		return price;
	}

	public boolean getAvailabilityStatus() {
		return this.isAvailable;
	}

	public int getUserId() {
		return this.userId;
	}

	// Setters
	public void setLibraryItemId(int id) {
		if (id >= 0) {
			this.libraryItemId = id;
		} else {
			throw new IllegalArgumentException(
					"Invalid Library Item ID format. Library Item ID should be an integer greater or equal to 0.");
		}
	}

	public void setTitle(String title) {
		if (title.trim().length() >= 2 && title.trim().length() <= 50) {
			this.title = title;
		} else {
			throw new IllegalArgumentException(
					"Invalid Library Item Title format. Library Item Title should be a string with between 2 and 50 characters.");
		}
	}

	public void setReleaseYear(int releaseYear) {
		if (releaseYear > 0 && releaseYear <= 2025) {
			this.releaseYear = releaseYear;
		} else {
			throw new IllegalArgumentException(
					"Invalid Library Item Release Year format. Library Item Release Year should be an integer greater than 0 and smaller or equal to 2025.");
		}
	}

	public void setPrice(float price) {
		if (price >= 0) {
			this.price = price;
		} else {
			throw new IllegalArgumentException(
					"Invalid Library Item Price format. Library Item Price should be a number greater or equal to 0.");
		}
	}

	public void setAvailabilityStatus(boolean availabilityStatus) {
		this.isAvailable = availabilityStatus;
	}

	public void setUserId(int userId) {
		if (libraryItemId >= 0) {
			this.userId = userId;
		}
	}

	@Override
	public String toString() {
		return "Library Item ID: " + this.getLibraryItemId() + ", Title: '" + this.getTitle() + "', Release Year: "
				+ this.getReleaseYear() + ", Price: $" + this.getPrice() + ", Available: "
				+ this.getAvailabilityStatus() + ", User ID: " + this.getUserId();
	}

}
