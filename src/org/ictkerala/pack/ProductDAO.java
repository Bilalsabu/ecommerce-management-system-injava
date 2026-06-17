package org.ictkerala.pack;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.*;

public class ProductDAO {

    public void addProduct(Product p) {

        try {
            Connection con = DbConnection.getConnection();

            String query =
                    "INSERT INTO products(product_name,price,quantity,category) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, p.getProductName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3,p.getQuantity());
            ps.setString(4, p.getCategory());

            int rows = ps.executeUpdate();


            if (rows > 0) {

                ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {

                    int productId = rs.getInt(1);

                    String inventoryQuery =
                            "INSERT INTO inventory(product_id, stock_quantity) VALUES(?, ?)";

                    PreparedStatement ps2 =
                            con.prepareStatement(inventoryQuery);

                    ps2.setInt(1, productId);
                    ps2.setInt(2, p.getQuantity());

                    ps2.executeUpdate();
                }

                System.out.println("Product Added Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewProducts() {

        try {

            Connection con = DbConnection.getConnection();

            String query = "SELECT * FROM products";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- PRODUCTS -----");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("product_id") + " | " +
                                rs.getString("product_name") + " | " +
                                rs.getDouble("price") + " | " +
                                rs.getInt("quantity") + " | " +
                                rs.getString("category")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateProduct(int productId, int quantity) {

            try {

                Connection con = DbConnection.getConnection();

                // 1. Update products table
                String query =
                        "UPDATE products SET quantity=? WHERE product_id=?";

                PreparedStatement ps =
                        con.prepareStatement(query);

                ps.setInt(1, quantity);
                ps.setInt(2, productId);

                int rows = ps.executeUpdate();

                // 2. Update inventory table
                String inventoryQuery =
                        "UPDATE inventory SET stock_quantity=? WHERE product_id=?";

                PreparedStatement ps2 =
                        con.prepareStatement(inventoryQuery);

                ps2.setInt(1, quantity);
                ps2.setInt(2, productId);

                ps2.executeUpdate();

                if (rows > 0) {
                    System.out.println("Product Updated Successfully");
                } else {
                    System.out.println("Product Not Found");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
    }
    public void deleteProduct(int productId) {
        try {
            Connection con = DbConnection.getConnection();

            // STEP 1: delete from inventory first
            String q1 = "DELETE FROM inventory WHERE product_id = ?";
            PreparedStatement ps1 = con.prepareStatement(q1);
            ps1.setInt(1, productId);
            ps1.executeUpdate();

            // STEP 2: delete from products
            String q2 = "DELETE FROM products WHERE product_id = ?";
            PreparedStatement ps2 = con.prepareStatement(q2);
            ps2.setInt(1, productId);

            int rows = ps2.executeUpdate();

            if (rows > 0)
                System.out.println("Product deleted successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void searchProduct(int productId) {

        try {

            Connection con = DbConnection.getConnection();

            String query =
                    "SELECT * FROM products WHERE product_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        rs.getInt("product_id") + " | " +
                                rs.getString("product_name") + " | " +
                                rs.getDouble("price") + " | " +
                                rs.getInt("quantity") + " | " +
                                rs.getString("category")
                );

            } else {
                System.out.println("Product Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Product getProductById(int productId) {

        Product product = null;

        try {

            Connection con = DbConnection.getConnection();

            String query =
                    "SELECT * FROM products WHERE product_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                product = new Product(

                        rs.getString("product_name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getString("category")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return product;
    }

    public double getPrice(int productId) {

        double price = 0;

        try {

            Connection con = DbConnection.getConnection();

            String query =
                    "SELECT price FROM products WHERE product_id = ?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                price = rs.getDouble("price");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return price;
    }
}