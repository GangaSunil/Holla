package de.buw.se;

import java.sql.SQLException;
import java.sql.Statement;

/**
 * Class responsible for registering users by storing their details in the database.
 */
public class SignupBackend 
{

    /**
     * Registers a new user by storing their details in the database.
     * @parameter name The name of the user.
     * @parameter username The username of the user.
     * @parameter password The password of the user.
     * @parameter email The email of the user.
     * @return True if registration is successful, false otherwise.
     */
    public static boolean Signup(String name, String username, String password, String email) 
    {
        try 
        {
            // Getting the SQL statement from the database connection
            Statement sql = DataBase.getSqlStatement();
            // Constructing the SQL query to insert user details into the database
            String query = "INSERT INTO USERS1 (name, user_name, password, email) VALUES ('" + name + "', '" + username + "', '" + password + "', '" + email + "')";
            // Executing the SQL query
            int rowsAffected = sql.executeUpdate(query);
            // Checking if rows were affected (i.e., if the query was successful)
            if (rowsAffected > 0) 
            {
                return true; // Registration successful
            } 
            else {
                return false; // Registration failed
            }
        } 
        catch (SQLException e) 
        {
            // Handling any SQL exceptions
            e.printStackTrace();
            return false; // Registration failed
        }
    }

}
