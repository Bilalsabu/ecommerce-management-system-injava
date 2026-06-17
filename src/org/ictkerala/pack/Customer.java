package org.ictkerala.pack;

public class Customer extends User {

    public Customer(int customerId, String username, String password) {
        super(customerId, username, password);

    }


    public void showMenu() {
        System.out.println("\n===== CUSTOMER MENU =====");
        System.out.println("1. View Products");
        System.out.println("2. Buy Product");
        System.out.println("3. View Orders");
        System.out.println("4. Logout");
        System.out.println("enter your choice");
    }
}