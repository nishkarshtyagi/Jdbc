package org.example;
import java.sql.*;
public class Jdbc_preparedStatement {

    public static void main(String[] args) throws SQLException {
        String query="Insert into jdbc values (?,?,?)";
        String url="jdbc:mysql://localhost:3306/jdbcpractice";
        String user="root";
        String pass="9634248430";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(Exception e)
        {
            throw new RuntimeException(e);
        }

        Connection connection = DriverManager.getConnection(url, user, pass);

        PreparedStatement preparedStatement = connection.prepareStatement(query);

        preparedStatement.setInt(1,2);
        preparedStatement.setString(2,"Sparsh");
        preparedStatement.setString(3,"2");

        preparedStatement.execute();
        connection.close();
    }
}
