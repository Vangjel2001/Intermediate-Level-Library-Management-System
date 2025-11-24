package models;

public class DVD extends LibraryItem {

    private String director;

    // To create an object in java and add it to the database
    public DVD(String title, int releaseYear, float price, boolean isAvailable, String director) {
        this(0, title, releaseYear, price, isAvailable, 0, director);
    }

    public DVD(int id, String title, int releaseYear, float price, boolean isAvailable, String director) {
        this(id, title, releaseYear, price, isAvailable, 0, director);
    }

    // To get an object from the database and display it in java
    public DVD(int id, String title, int releaseYear, float price, boolean isAvailable, int userId, String director) {
        super(id, title, releaseYear, price, isAvailable, userId);
        this.setDirector(director);
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        if (director.trim().length() >= 2 && director.trim().length() <= 25) {
            this.director = director;
        } else {
            throw new IllegalArgumentException(
                    "Invalid DVD Director format. DVD Director should be a string with between 2 and 25 characters.");
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", DVD Director: " + this.getDirector();
    }

}
