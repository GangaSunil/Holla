package de.buw.se;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Class representing the user interface for chat.
 */
public class ChatFrontend extends JFrame 
{

    private String sender;
    private String receiver;
    private JTextArea chatscreen;
    private JTextField messagebox;

    /**
     * Constructor for ChatFrontend class.
     * @parameter sender The username of the sender.
     * @parameter receiver The username of the receiver.
     */
    public ChatFrontend(String sender, String receiver) 
    {
        this.sender = sender;
        this.receiver = receiver;

        // Setting up the frame
        setTitle("Chat with " +  receiver);
        setSize(600, 400);
        
        // Creating the chat window
        JPanel chatwindow = new JPanel(new BorderLayout()) 
        {
            @Override
            protected void paintComponent(Graphics g) 
            {
                super.paintComponent(g); 
                // Setting background image
                ImageIcon chat_icon = new ImageIcon("login_page1.jpg");
                Image chatBG = chat_icon.getImage();
                g.drawImage(chatBG, 0, 0, getWidth(), getHeight(), this);
            }
        };
        
        setContentPane(chatwindow);
        setVisible(true);

        // Setting up chat screen
        chatscreen = new JTextArea(10, 30);
        chatscreen.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(chatscreen);

        // Setting up message area
        messagebox = new JTextField(30);
        messagebox.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
            	SendMessage();
            }
        });

        // Setting up send button
        JButton sendbutton = new JButton("Send");
        sendbutton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
            	SendMessage();
            }
        });

        // Setting up input panel
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.add(messagebox, BorderLayout.CENTER);
        inputPanel.add(sendbutton, BorderLayout.EAST);
        chatwindow.add(scrollPane, BorderLayout.CENTER);
        chatwindow.add(inputPanel, BorderLayout.SOUTH);

        // Start a thread to regularly refresh messages
        new Thread(new Runnable() 
        {
            @Override
            public void run() 
            {
                while (true) 
                {
                	RefreshMessages();
                    try 
                    {
                        Thread.sleep(500); // Refresh every .5 seconds
                    } 
                    catch (InterruptedException e) 
                    {
                    	e.printStackTrace();
                    }
                }
            }
        }).start();
    }

    /**
     * Method to send a message.
     */
    private void SendMessage() 
    {
        String message = messagebox.getText();
        if (!message.isEmpty()) 
        {
            // Save message in the database
        	ChatBackend.StoreMessage(sender, receiver, message);
            messagebox.setText(""); // Clear message field
        }
    }

    /**
     * Method to refresh messages in the chat area.
     */
    private void RefreshMessages() 
    {
        // Get messages from the database
        List<String> messages = ChatBackend.FetchMessages(sender,receiver);
        chatscreen.setText(""); // Clear chat area
        // Append each message to the chat area
        for (String message : messages) 
        {
        	chatscreen.append(message + "\n");
        }
    }
}
