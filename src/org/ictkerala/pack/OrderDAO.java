package org.ictkerala.pack;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class OrderDAO {

    public void placeOrder(Order order) {

        try {

            Connection con = DbConnection.getConnection();

            String query=
                    "INSERT INTO Orders(user_id, product_id, quantity, total_price) VALUES(?,?,?,?)";


            PreparedStatement ps = con.prepareStatement(query);


            ps.setInt(1,order.getuserId());
            ps.setInt(2, order.getProductId());
            ps.setInt(3,order.getQuantity());
            ps.setDouble(4,order.getTotalPrice());

            System.out.println("User ID being inserted = " + order.getuserId());


            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Order Placed Successfully");
            }

        }
           catch(Exception e) {
                e.printStackTrace();
           }
    }

    public void viewOrders() {

        try {

            Connection con = DbConnection.getConnection();

            String query = "SELECT o.order_id, u.username AS customer_name, p.product_name, o.quantity, o.total_price " +
                           "FROM orders o " +
                           "INNER JOIN users u ON o.user_id = u.user_id " +
                           "INNER JOIN products p ON o.product_id = p.product_id";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- ORDERS -----");

            while (rs.next()) {
                System.out.println("orderID: " + rs.getInt("order_id"));
                System.out.println("customer name: " + rs.getString("customer_name"));
                System.out.println("product name: " + rs.getString("product_name"));
                System.out.println("price: " + rs.getDouble("total_price"));
                System.out.println("quantiy: " + rs.getInt("quantity"));
                System.out.println("-------------------------");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void viewOrders(int userId) {

        try {

            Connection con = DbConnection.getConnection();

            String query = "SELECT o.order_id, u.username AS customer_name, p.product_name, o.quantity, o.total_price " +
                           "FROM orders o " +
                           "INNER JOIN users u ON o.user_id = u.user_id " +
                           "INNER JOIN products p ON o.product_id = p.product_id " +
                           "WHERE o.user_id = ?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- MY ORDERS -----");

            boolean hasOrders = false;
            while (rs.next()) {
                hasOrders = true;
                System.out.println("orderID: " + rs.getInt("order_id"));
                System.out.println("customer name: " + rs.getString("customer_name"));
                System.out.println("product name: " + rs.getString("product_name"));
                System.out.println("price: " + rs.getDouble("total_price"));
                System.out.println("quantiy: " + rs.getInt("quantity"));
                System.out.println("-------------------------");
            }

            if (!hasOrders) {
                System.out.println("You have no orders.");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
