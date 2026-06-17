package org.ictkerala.pack;


import java.util.Scanner;

public class ProjMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();

        while (true) {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Register (Customer)");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                // REGISTER (ONLY CUSTOMER)
                case 1: {
                    System.out.print("Enter username: ");
                    String cu = sc.next();

                    System.out.print("Enter password: ");
                    String cp = sc.next();

                    userDAO.register(cu, cp, "customer");
                    break;
                }
                case 2: {
                    while (true) {
                        System.out.println("\n===== E-COMMERCE INVENTORY MANAGEMENT SYSTEM =====");
                        System.out.println("1. Admin Login");
                        System.out.println("2. Seller Login");
                        System.out.println("3. Customer Login");
                        System.out.println("4. Exit");

                        System.out.print("Enter Choice: ");
                        int loginChoice = sc.nextInt();

                        switch (loginChoice) {

                            case 1: {

                                sc.nextLine();

                                System.out.print("Enter Username: ");
                                String adminUsername = sc.nextLine();

                                System.out.print("Enter Password: ");
                                String adminPassword = sc.nextLine();

                                userDAO = new UserDAO();

                                boolean success =
                                        userDAO.login(adminUsername, adminPassword, "Admin");

                                if (success) {

                                    System.out.println("Admin Login Successful");
                                    Admin admin = new Admin(1, adminUsername, adminPassword);

                                    boolean adminLoggedIn = true;
                                    while (adminLoggedIn) {

                                        admin.showMenu();
                                        int adminChoice = sc.nextInt();

                                        userDAO = new UserDAO();
                                        ProductDAO productDAO = new ProductDAO();
                                        OrderDAO orderDAO = new OrderDAO();
                                        InventoryDAO inventoryDAO = new InventoryDAO();

                                        switch (adminChoice) {

                                            case 1:


                                                System.out.print("Enter Username: ");
                                                String username = sc.next();

                                                System.out.print("Enter Password: ");
                                                String password = sc.next();

                                                System.out.print("Enter Role(Admin/Seller/Customer): ");
                                                String role = sc.next();


                                                userDAO.addUser(username, password, role);

                                                break;

                                            case 2:

                                                userDAO.viewUsers();

                                                break;

                                            case 3:

                                                System.out.print("Enter User ID: ");

                                                int searchId = sc.nextInt();

                                                userDAO.searchUser(searchId);

                                                break;

                                            case 4:

                                                System.out.print("Enter User ID: ");

                                                int deleteId = sc.nextInt();

                                                userDAO.deleteUser(deleteId);

                                                break;

                                            case 5:

                                                productDAO.viewProducts();

                                                break;

                                            case 6:

                                                orderDAO.viewOrders();

                                                break;
                                            case 7:

                                                inventoryDAO.viewProductInventory();
                                                break;

                                            case 8:

                                                System.out.println("Logged Out");
                                                adminLoggedIn = false;
                                                break;

                                            default:

                                                System.out.println("Invalid Choice");
                                        }
                                    }

                                } else {
                                    System.out.println("Invalid Admin Login");
                                }

                                break;
                            }

                            case 2:

                                sc.nextLine();

                                System.out.print("Enter Username: ");
                                String sellerUsername = sc.nextLine();

                                System.out.print("Enter Password: ");
                                String sellerPassword = sc.nextLine();

                                UserDAO userDAO2 = new UserDAO();

                                boolean sellerSuccess =
                                        userDAO2.login(sellerUsername, sellerPassword, "Seller");

                                if (sellerSuccess) {

                                    System.out.println("Seller Login Successful");
                                    Seller seller =
                                            new Seller(2, sellerUsername, sellerPassword);

                                    boolean sellerLoggedIn = true;
                                    while (sellerLoggedIn) {

                                        seller.showMenu();

                                        int sellerChoice = sc.nextInt();

                                        ProductDAO productDAO = new ProductDAO();
                                        InventoryDAO inventoryDAO = new InventoryDAO();


                                        switch (sellerChoice) {
                                            case 1:


                                                System.out.print("Enter Product Name: ");
                                                String name = sc.next();

                                                System.out.print("Enter Price: ");
                                                double price = sc.nextDouble();

                                                System.out.print("Enter Quantity: ");
                                                int quantity = sc.nextInt();
                                                sc.nextLine();


                                                String[] categories = {
                                                        "Electronics",
                                                        "Clothing",
                                                        "Books",
                                                        "Home Appliances",
                                                        "Sports"
                                                };

                                                System.out.println("Select Category");

                                                for(int i = 0; i < categories.length; i++) {
                                                    System.out.println((i + 1) + ". " + categories[i]);
                                                }

                                                int  catchoice = sc.nextInt();


                                                String category = categories[catchoice- 1];



                                                Product product =
                                                        new Product(name, price, quantity, category);

                                                productDAO.addProduct(product);

                                                break;

                                            case 2:

                                                productDAO.viewProducts();

                                                break;

                                            case 3:

                                                System.out.print("Enter Product ID: ");
                                                int updateId = sc.nextInt();

                                                System.out.print("Enter New Quantity: ");
                                                int newQuantity = sc.nextInt();

                                                productDAO.updateProduct(
                                                        updateId,
                                                        newQuantity
                                                );

                                                break;

                                            case 4:

                                                System.out.print("Enter Product ID: ");
                                                int deleteId = sc.nextInt();

                                                productDAO.deleteProduct(deleteId);

                                                break;

                                            case 5:

                                                System.out.print("Enter Product ID: ");
                                                int searchId = sc.nextInt();

                                                productDAO.searchProduct(searchId);

                                                break;

                                            case 6:

                                                inventoryDAO.viewProductInventory();
                                                break;

                                            case 7:

                                                System.out.println("Logged Out");
                                                sellerLoggedIn = false;
                                                break;

                                            default:

                                                System.out.println("Invalid Choice");
                                        }
                                    }

                                } else {

                                    System.out.println("Invalid Seller Login");
                                }

                                break;

                            case 3:

                                sc.nextLine();

                                System.out.print("Enter Username: ");
                                String customerUsername = sc.nextLine();

                                System.out.print("Enter Password: ");
                                String customerPassword = sc.nextLine();

                                UserDAO userDAO1 = new UserDAO();

                                boolean customerSuccess = userDAO1.login(
                                        customerUsername,
                                        customerPassword,
                                        "Customer"
                                );

                                if (customerSuccess) {

                                    System.out.println("Customer Login Successful");
                                    int userId = userDAO1.getUserIdByUsername(customerUsername);

                                    Customer customer =
                                            new Customer(
                                                    userId,
                                                    customerUsername,
                                                    customerPassword
                                            );


                                    boolean customerLoggedIn = true;
                                    while (customerLoggedIn) {

                                        customer.showMenu();
                                        int customerChoice = sc.nextInt();

                                        ProductDAO productDAO = new ProductDAO();
                                        OrderDAO orderDAO = new OrderDAO();
                                        InventoryDAO inventoryDAO = new InventoryDAO();

                                        

                                        switch (customerChoice) {
                                            case 1:

                                                productDAO.viewProducts();

                                                break;

                                            case 2:


                                                System.out.print("Enter Product ID: ");
                                                int productId = sc.nextInt();

                                                System.out.print("Enter Quantity: ");
                                                int quantity = sc.nextInt();

                                                Product product =
                                                        productDAO.getProductById(productId);

                                                if (product == null) {

                                                    System.out.println("Product Not Found");
                                                    break;
                                                }

                                                if (quantity > product.getQuantity()) {

                                                    System.out.println("Insufficient Stock");
                                                    break;
                                                }


                                                double price = productDAO.getPrice(productId);
                                                double totalPrice = price * quantity;

                                                System.out.println("Price = " + price);
                                                System.out.println("Quantity = " + quantity);
                                                System.out.println("Total Price = " + totalPrice);

                                                System.out.println("userId = " + userId);

                                                System.out.println("userId = " + userId);

                                                Order order =
                                                        new Order(
                                                                userId,
                                                                productId,
                                                                quantity,
                                                                totalPrice
                                                        );

                                                orderDAO.placeOrder(order);

                                                int newQuantity =
                                                        product.getQuantity() - quantity;

                                                productDAO.updateProduct(
                                                        productId,
                                                        newQuantity
                                                );

                                                break;

                                            case 3:

                                                orderDAO.viewOrders(userId);

                                                break;

                                            case 4:

                                                System.out.println("Logged Out");
                                                customerLoggedIn = false;
                                                break;

                                            default:

                                                System.out.println("Invalid Choice");
                                        }
                                    }

                                } else {

                                    System.out.println("Invalid Customer Login");
                                }

                                break;

                            case 4:
                                System.out.println("Thank You");
                                System.exit(0);

                            default:
                                System.out.println("Invalid Choice");
                        }

                    }

                }
                case 3: {
                    System.out.println("Thank You");
                    System.exit(0);

                }
                default: {
                    System.out.println("Invalid Choice");
                }


            }
        }
    }
}











