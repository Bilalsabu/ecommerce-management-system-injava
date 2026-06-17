package org.ictkerala.pack;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class UserDAO {
    int userid;
    public void addUser( String username, String password, String role) {
        try {

            Connection con = DbConnection.getConnection();

            String query =
                    "INSERT INTO users(username,password,role) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);


            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);

            ps.executeUpdate();

            System.out.println("User Added Successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
        public void viewUsers() {

            try {

                Connection con =
                        DbConnection.getConnection();

                String query =
                        "SELECT * FROM users";

                PreparedStatement ps =
                        con.prepareStatement(query);

                ResultSet rs =
                        ps.executeQuery();

                while (rs.next()) {

                    System.out.println(
                            rs.getInt("user_id") + " | " +
                                    rs.getString("username") + " | " +
                                    rs.getString("role")
                    );
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        public void deleteUser(int id){


            try {

                Connection con =
                        DbConnection.getConnection();

                String query =
                        "DELETE FROM users WHERE user_id=?";

                PreparedStatement ps =
                        con.prepareStatement(query);

                ps.setInt(1, id);

                int rows =
                        ps.executeUpdate();

                if (rows > 0)
                    System.out.println("User Deleted");

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        public void searchUser(int id) {

            try {

                Connection con =
                        DbConnection.getConnection();

                String query =
                        "SELECT * FROM users WHERE user_id=?";

                PreparedStatement ps =
                        con.prepareStatement(query);

                ps.setInt(1, id);

                ResultSet rs =
                        ps.executeQuery();

                if (rs.next()) {

                    System.out.println(
                            rs.getInt("user_id") + " | " +
                                    rs.getString("username") + " | " +
                                    rs.getString("role")
                    );
                } else {
                    System.out.println("No user exists with this user ID");
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    public void register(String username, String password, String role) {

        try {
            Connection con = DbConnection.getConnection();

            String query = "INSERT INTO users(username, password, role) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("User Registered Successfully");
            } else {
                System.out.println("Registration Failed");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


        public boolean login(String username, String password, String role) {

            try {

                Connection con =
                        DbConnection.getConnection();

                String query =
                        "SELECT * FROM users " + "WHERE username=? AND password=? AND role=?";

                PreparedStatement ps =
                        con.prepareStatement(query);

                ps.setString(1, username);
                ps.setString(2, password);
                ps.setString(3, role);

                ResultSet rs =
                        ps.executeQuery();

                return rs.next();

            } catch (Exception e) {

                System.out.println(e.getMessage());
            }

            return false;
        }

    public int getUserId() {
        return userid;
    }
    public int getUserIdByUsername(String username) {

        int userId = 0;

        try {
            Connection con = DbConnection.getConnection();

            String query =
                    "SELECT user_id FROM users WHERE username = ?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                userId = rs.getInt("user_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return userId;
    }
}

