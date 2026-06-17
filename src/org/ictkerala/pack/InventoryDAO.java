package org.ictkerala.pack;



import java.sql.*;

public class InventoryDAO {

    public void viewInventory() {

        try {

            Connection con =
                    DbConnection.getConnection();

            String query =
                    "SELECT * FROM inventory";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("inventory_id")
                                + " | " +
                                rs.getInt("product_id")
                                + " | " +
                                rs.getInt("stock_quantity")
                );
            }

        } catch(Exception e) {

            System.out.println(e.getMessage());
        }
    }

    public void viewProductInventory() {

        try {

            Connection con =
                    DbConnection.getConnection();

            String query =
                    "SELECT p.product_id, " +
                            "p.product_name, " +
                            "i.stock_quantity " +
                            "FROM products p " +
                            "INNER JOIN inventory i " +
                            "ON p.product_id=i.product_id";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\nPRODUCT | STOCK");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("product_id")
                                + " | " +
                                rs.getString("product_name")
                                + " | " +
                                rs.getInt("stock_quantity")
                );
            }

        } catch(Exception e) {

            System.out.println(e.getMessage());
        }
    }
}

