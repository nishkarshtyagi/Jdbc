package org.example;

import java.sql.*;

public class Jdbc_Statement {
    public static void main(String[] args) throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (Exception e)
        {
            throw new RuntimeException(e);
        }
        String url="jdbc:mysql://localhost:3306/jdbcpractice";
        String user="root";
        String pass="9634248430";
        Connection connection = DriverManager.getConnection(url, user, pass);

        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("Select * from jdbc");

        while(resultSet.next())
        {
            System.out.print(resultSet.getInt(1)+" - ");
            System.out.print(resultSet.getString(2)+" - ");
            System.out.println(resultSet.getString(3));
        }

    }
}