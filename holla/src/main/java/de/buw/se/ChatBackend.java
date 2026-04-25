package de.buw.se;

import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

/**
 * Class responsible for saving and fetching them from the database.
 */
public class ChatBackend 
{

    /**
     * Saves a message in the database.
     * @parameter sender The sender of the message.
     * @parameter receiver The receiver of the message.
     * @parameter message The content of the message.
     */
    public static void StoreMessage(String sender, String receiver, String message)
    {
        try 
        {
            // Creating a SQL statement
            Statement sql = DataBase.createTable();
            // Constructing the SQL query to insert the message into the database
            String query = "INSERT INTO messages (sender, receiver, message) VALUES ('"+ sender +"','"+ receiver +"','"+ message +"')";
            // Executing the SQL query
            int resultSet = sql.executeUpdate(query);
        } 
        catch (SQLException e) 
        {
            // Handling SQL exceptions
            System.out.println("Failed to save message: " + e.getMessage());
        }
    }
    
    /**
     * Retrieves messages between two users from the database.
     * @parameter sender The sender of the messages.
     * @parameter receiver The receiver of the messages.
     * @return A list of messages exchanged between the sender and receiver.
     */
    public static List<String> FetchMessages(String sender, String receiver) 
    {
        List<String> messages = new ArrayList<>();
        try 
        {
            // Creating a SQL statement
            Statement sql = DataBase.createTable();
            // Constructing the SQL query to fetch messages from the database
            String query = "SELECT * FROM messages WHERE (sender = '"+sender+"' AND receiver = '"+receiver+"') OR (sender = '"+receiver+"' AND receiver = '"+sender+"') ORDER BY timestamp";
            // Executing the SQL query and retrieving the result set
            try(ResultSet resultSet = sql.executeQuery(query)) 
            {
                // Iterating through the result set
                while (resultSet.next()) 
                {
                    // Constructing the message format
                    String message = resultSet.getString("sender") + ": " + resultSet.getString("message");
                    // Adding the message to the list
                    messages.add(message);
                }
            }
        } 
        catch (SQLException e) 
        {
            // Handling SQL exceptions
            System.out.println("Failed to fetch messages: " + e.getMessage());
        }
        return messages;
    }
}
