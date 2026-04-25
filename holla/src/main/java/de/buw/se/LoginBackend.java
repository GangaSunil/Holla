package de.buw.se;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Class responsible for user authentication during login.
 */
public class LoginBackend 
{
    /**
     * Authenticates a user based on provided username and password.
     * @parameter username The username of the user.
     * @parameter password The password of the user.
     * @return True if authentication is successful, false otherwise.
     */
    public static boolean authentication(String username, String password) 
    {
        try 
        {
            // Establishing a connection to the database
            Connection connection = DriverManager.getConnection("jdbc:h2:./src/main/resources/Users1;AUTO_SERVER=TRUE");
            // Creating a statement for executing SQL queries
            Statement sql = connection.createStatement();
            // Constructing the SQL query to check if the user exists and the password is correct
            String query = "SELECT * FROM USERS1 WHERE user_name = '"+username+"' AND password = '"+password+"'";
            // Executing the SQL query
            ResultSet resultSet = sql.executeQuery(query);
            // If the data is present, then login is successful
            return resultSet.next();
        } 
        catch (SQLException e) 
        {
            // Handling any SQL exceptions
            e.printStackTrace();
            return false;
        }
    }
}
