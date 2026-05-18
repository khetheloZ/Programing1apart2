package com.mycompany.programing1apart2;

public class Login {

    // Private fields to store user account details
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String cellNumber;

    // Constructor to set up a new Login object with all user details
    public Login(String username, String password, String firstName, String lastName, String cellNumber) {
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.cellNumber = cellNumber;
    }

    // Checks that the username contains an underscore and is no more than 5 characters
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    // Checks that the password meets all complexity requirements
    public boolean checkPasswordComplexity() {

        // Password must be at least 8 characters
        if (password.length() < 8) {
            return false;
        }

        // Flags to track which complexity requirements have been met
        boolean hasUpper   = false;
        boolean hasDigit   = false;
        boolean hasSpecial = false;

        // Loop through each character and check what type it is
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (!Character.isLetterOrDigit(c)) {
                // Any character that is not a letter or digit counts as special
                hasSpecial = true;
            }
        }

        // All three requirements must be met for the password to be valid
        return hasUpper && hasDigit && hasSpecial;
    }

    // Checks that the cell number has an international code and is the correct length
    // Regex pattern researched from: https://www.w3schools.com/java/java_regex.asp
    public boolean checkCellPhoneNumber() {
        return cellNumber.matches("^\\+\\d{1,3}\\d{1,10}$") && cellNumber.length() <= 13;
    }

    // Validates all fields and returns the appropriate registration message
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted; please ensure it contains '_' and is max 5 characters.";
        }
        if (!checkPasswordComplexity()) {
            return "Password must be 8+ chars, with capital letter, number, and special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell number incorrect or missing international code.";
        }
        // All checks passed, registration is successful
        return "Username successfully captured.\n"
             + "Password successfully captured.\n"
             + "Cell phone number successfully added.";
    }

    // Checks if the entered username and password match the stored account details
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    // Returns a welcome message on successful login or an error message on failure
    public String returnLoginStatus(boolean isLoggedIn) {
        if (isLoggedIn) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // Getter methods to access private fields
    public String getUsername()    { return username; }
    public String getFirstName()   { return firstName; }
    public String getLastName()    { return lastName; }
    public String getCellNumber()  { return cellNumber; }
}
