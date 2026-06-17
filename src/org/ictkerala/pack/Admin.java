package org.ictkerala.pack;


public class Admin extends User
{




    public Admin(int id, String username, String password) {
        super(id, username, password);
    }


    public void showMenu() {

        System.out.println("------ ADMIN MENU ------");
        System.out.println("1. Add User");
        System.out.println("2.View User");
        System.out.println("3.Search User");
        System.out.println("4.Delete User");
        System.out.println("5.Veiw Product report");
        System.out.println("6. View Order Report");
        System.out.println("7. View inventory");
        System.out.println("8. Logout");
        System.out.println("enter your choice");
    }
}