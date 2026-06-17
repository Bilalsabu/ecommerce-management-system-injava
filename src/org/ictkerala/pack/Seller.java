package org.ictkerala.pack;

class Seller extends User {

    public Seller(int id, String username, String password) {
        super(id, username, password);
    }

    public void showMenu() {
        System.out.println("\n===== SELLER MENU =====");
        System.out.println("1. Add Product");
        System.out.println("2. View Product");
        System.out.println("3. Update Product");
        System.out.println("4. Delete Product");
        System.out.println("5. Search Product");
        System.out.println("6. View inventory");
        System.out.println("7. Logout");
        System.out.println("enter your choice");
    }
}