/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contactsapp;

/**
 *
 * @author shaun
 */
public class Contacts {
    private String name;
    private String number;
    private String email;

    // Default constructor
    public Contacts() {
        this.name = "";
        this.number = "";
        this.email = "";
    }

    // Overloaded constructor
    public Contacts(String name, String number, String email) {
        this.name = name;
        this.number = number;
        this.email = email;
    }

    // Getters
    public String getName() { return name; }
    public String getNumber() { return number; }
    public String getEmail() { return email; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setNumber(String number) { this.number = number; }
    public void setEmail(String email) { this.email = email; }

    // Method to return details as a string
    public String getDetails() {
        return "Name: " + name + "\nNumber: " + number + "\nEmail: " + email;
    }
}

