package org.ictkerala.pack;


abstract public class User
{

    int id;
    String username;
    String password;

    public User(int id, String username, String password) {

        this.id = id;
        this.username = username;
        this.password = password;
    }

    // Abstract method
    public abstract void showMenu();
}

