package models;

public class Administrator {
    // administratorName administratorPassword
    // getters, setters with exceptions and validations, constructors, toString()
    private String administratorName;
    private String administratorPassword;

    public Administrator(String administratorName, String administratorPassword) {
        this.setAdministratorName(administratorName);
        this.setAdministratorPassword(administratorPassword);
    }

    public String getAdministratorName() {
        return administratorName;
    }

    public String getAdministratorPassword() {
        return administratorPassword;
    }

    public void setAdministratorName(String administratorName) {
        if (administratorName.trim().length() >= 2 && administratorName.trim().length() <= 25) {
            this.administratorName = administratorName;
        } else {
            throw new IllegalArgumentException(
                    "Invalid Administrator Name format. Administrator Name should be a string with between 2 and 25 characters.");
        }
    }

    public void setAdministratorPassword(String administratorPassword) {
        if (administratorPassword.trim().length() >= 4 && administratorPassword.trim().length() <= 25) {
            this.administratorPassword = administratorPassword;
        } else {
            throw new IllegalArgumentException(
                    "Invalid Administrator Password format. Administrator Password should be a string with between 4 and 25 characters.");
        }
    }

    @Override
    public String toString() {
        return "Administrator Name: " + this.getAdministratorName() + ", Administrator Password: "
                + this.getAdministratorPassword() + "\n";
    }

}
