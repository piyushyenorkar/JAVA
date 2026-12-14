/*
 * This program demonstrates how to connect to an Oracle database using JDBC
 * and execute a SQL query.
 * It uses the sun.jdbc.odbc.JdbcOdbcDriver to connect to the database.
 */
package CRUD;

import java.sql.*;

public class JDBCDemo {

    public static void main(String args[]) 
        throws SQLException, ClassNotFoundException 
    {
        String url = "jdbc:mysql://localhost:3306";
        String username ="rooscott";
        String password = "tiger";
        String query 
            = "insert into students values(109, 'bhatt')";

        // Load driver class
        // Class.forName(driverClassName);

        // Obtain a connection
        Connection con = DriverManager.getConnection(
            url, username, password);

        // Obtain a statement
        Statement st = con.createStatement();

        // Execute the query
        int count = st.executeUpdate(query);
        System.out.println(
            "number of rows affected by this query= "
            + count);

        // Closing the connection as per the
        // requirement with connection is completed
        con.close();

    }
} // class
