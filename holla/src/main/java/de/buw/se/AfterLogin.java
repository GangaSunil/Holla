package de.buw.se;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;


/**
 * Class for fetching data from the database and displaying it in a UI.
 */
public class AfterLogin extends JFrame 
{
    private ArrayList<JButton> buttons;
    private String recipient;

    /**
     * Constructor for FetchDataFromDatabase class.
     * @parameter sender The username of the sender.
     */
    public AfterLogin(String sender) 
    {
        // Setting up the frame
        setTitle("Holla..");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Creating the panel for displaying user data
        JPanel landingpage = new JPanel(new GridLayout(0, 2, 2, 2)) 
        {
            // Painting the background image
            protected void paintComponent(Graphics g) 
            {
            	super.paintComponent(g);
            	ImageIcon afterlogin_Icon = new ImageIcon("afterloginBG.jpg");
            	Image afterloginBG = afterlogin_Icon.getImage();
                g.drawImage(afterloginBG, 0, 0, getWidth(), getHeight(), this);
            }
        };

        // Setting up the layout for user data display
        buttons = new ArrayList<>();

        // Fetching usernames from the database
        getUsernames(sender);

        // Adding buttons for each fetched username
        for (JButton button : buttons) {
        	landingpage.add(button);
            button.addActionListener(new ActionListener() 
            {
                @Override
                public void actionPerformed(ActionEvent e) 
                {
                	// Setting recipient when button is clicked
                	recipient=button.getText();
                    // Opening chat UI with sender and recipient
                	ChatFrontend chatfrontend = new ChatFrontend(sender, recipient);
                	chatfrontend.setVisible(true);
                }
            });
        }

        // Adding user data panel to a scrollable pane
        JScrollPane scrollPane = new JScrollPane(landingpage);
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        // Setting up the search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        // Text field for search
        StadiumTextField searchField = new StadiumTextField(30);
        searchField.setPreferredSize(new Dimension(250, 30));
        searchField.setHorizontalAlignment(JTextField.CENTER);
        searchField.setBorder(null);
        
        // Button for search
        StadiumButtongreen searchButton = new StadiumButtongreen("Search");
        searchButton.setPreferredSize(new Dimension(100, 30));
        searchButton.setBorder(null);
        searchButton.setBackground(new Color(181, 229, 80)); 
        Font fonts1 = searchButton.getFont();
        searchButton.setFont(new Font(fonts1.getName(), Font.BOLD, 16));
        searchButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                // Getting the search text
                String searchText = searchField.getText();
                // Perform search operation
                searchInDatabase(searchText);
            }
        });
        
        // Adding search components to the search panel
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        
        // Adding search panel to the frame
        getContentPane().add(searchPanel, BorderLayout.NORTH);

        // Setting frame visibility and resizable properties
        setVisible(true);
        setResizable(false);
    }

    /**
     * Fetches usernames from the database and adds corresponding buttons to the UI.
     * @parameter sender The username of the sender.
     */
    private void getUsernames(String sender) {
    	
        try 
        {
        	// Getting the SQL statement from the database connection
        	Statement sql = DataBase.getSqlStatement();
        	// Constructing the SQL query to fetch usernames
        	String query = "SELECT user_name FROM USERS1 where user_name not in ('"+sender+"')";
        	try
        	(
        			ResultSet resultSet = sql.executeQuery(query))
        			{
                	while (resultSet.next()) 
                	{
                		// Getting username from the result set
                		String username = resultSet.getString("user_name");
                		// Creating button for the username
                		StadiumButtongreen button = new StadiumButtongreen(username);
                		buttons.add(button); // Adding button to the list
                	}
                sql.close(); // Closing the SQL statement
                }
        } 
        catch (SQLException e) 
        {
         e.printStackTrace();
        }
    }
    
    /**
     * Searches the database based on the provided search text.
     * @parameter searchText The text to be searched.
     */
    private void searchInDatabase(String searchText) {
        // For future implementation
        // Implement search functionality here
        // You can use the searchText to search in the database
        // Update the UI accordingly with the search results
        // For now, let's just print the search text
        System.out.println("Searching for: " + searchText);
    }
}
