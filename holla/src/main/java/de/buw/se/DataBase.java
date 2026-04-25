package de.buw.se;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DataBase {
	  private static final String FILE_NAME = "src/main/resources/Users1";

	  public static Statement getSqlStatement() {
	    try {
	      
	      Class.forName("org.h2.Driver");
	      Connection conn = DriverManager.getConnection("jdbc:h2:./" + "src/main/resources/Users1" + ";AUTO_SERVER=TRUE");
	  
	      Statement stmt = conn.createStatement();
	  
	      String createQ = "CREATE TABLE IF NOT EXISTS USERS1 ("
          + "user_name VARCHAR(100) PRIMARY KEY,"
          + "name VARCHAR(100) NOT NULL,"
          + "email VARCHAR(100) NOT NULL UNIQUE,"
          + "password VARCHAR(100) NOT NULL"
          + ")";
	      stmt.executeUpdate(createQ);
	      return stmt;
	    } catch (Exception e) {
	      e.printStackTrace();
	    }
	    return null;
	  }
	  
	  private static final String FILE_NAME1 = "src/main/resources/Users1";
	  public static Statement createTable() {
	        try {
	        	Class.forName("org.h2.Driver");
	        	Connection connection = DriverManager.getConnection("jdbc:h2:./" + "src/main/resources/messages" + ";AUTO_SERVER=TRUE");
	        	Statement sql = connection.createStatement();
	            String query = "CREATE TABLE IF NOT EXISTS messages (" +
	                    "id INT AUTO_INCREMENT PRIMARY KEY," +
	                    "sender VARCHAR(100) NOT NULL," +
	                    "receiver VARCHAR(100) NOT NULL," +
	                    "message TEXT NOT NULL," +
	                    "timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
	            sql.executeUpdate(query);
	            return sql;
		    } catch (Exception e) {
		      e.printStackTrace();
		    }
		    return null;
		  }
	}  

