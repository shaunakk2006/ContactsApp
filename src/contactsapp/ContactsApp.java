/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package contactsapp;

import javax.swing.JOptionPane;

/**
 *
 * @author shaun
 */
public class ContactsApp {

    public static void main(String[] args) {
        String name, number, email;

        // Declare and create objects
        Contacts myContacts = new Contacts();

        // Empty business instance
        Contacts b1 = new Contacts();

        // Add details to the business contact
        b1.setName("Shauna");
        b1.setNumber("11111");
        b1.setEmail("shauna@gmail.com");

        JOptionPane.showMessageDialog(null, "Your business contacts information is Name: " + b1.getName() +"\nNumber: " + b1.getNumber() + "\nEmail: " + b1.getEmail());

        // Using overloaded constructor
        Contacts b2 = new Contacts("Joe", "12345", "joe@gmail.com");
        JOptionPane.showMessageDialog(null, "Name: " + b2.getName() +"\nNumber: " + b2.getNumber() + "\nEmail: " + b2.getEmail());

        Contacts b3 = new Contacts("Emma", "14325", "emma@gmail.com");
        JOptionPane.showMessageDialog(null, "Name: " + b3.getName() +"\nNumber: " + b3.getNumber() + "\nEmail: " + b3.getEmail());


        JOptionPane.showMessageDialog(null, "Your personal contacts information is:");

        // Empty personal contact instance
        Contacts p1 = new Contacts();

        // Add details to the personal contact
        p1.setName("Jake");
        p1.setNumber("22222");
        p1.setEmail("jake@gmail.com");

        JOptionPane.showMessageDialog(null, "Your personal contacts information is Name: " + p1.getName() +"\nNumber: " + p1.getNumber() + "\nEmail: " + p1.getEmail());

        Contacts p2 = new Contacts("Rachel", "33333", "rachel@gmail.com");
        JOptionPane.showMessageDialog(null, "Name: " + p2.getName() +"\nNumber: " + p2.getNumber() + "\nEmail: " + p2.getEmail());

        Contacts p3 = new Contacts("Emma", "14325", "emma@gmail.com");
        JOptionPane.showMessageDialog(null, "Name: " + p3.getName() +"\nNumber: " + p3.getNumber() + "\nEmail: " + p3.getEmail());

        // Input for new contact details
        name = JOptionPane.showInputDialog(null, "Enter name: ");
        number = JOptionPane.showInputDialog(null, "Enter number: ");
        email = JOptionPane.showInputDialog(null, "Enter email: ");

        // Create a new contact based on the input
        Contacts newContacts = new Contacts(name, number, email);
        JOptionPane.showMessageDialog(null, "New contact created: \n" + newContacts.getDetails());
    }
}
