package org.ictkerala.pack;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {



    public static Connection getConnection()
    {
        Connection con=null;
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ecommerce",
                    "root",
                    "31032007");


        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }

        return con;
    }
}