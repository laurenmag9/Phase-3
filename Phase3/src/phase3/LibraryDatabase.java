package phase3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class LibraryDatabase {

	public static void main (String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mangalibrary", "root", "thisismypassword25!");
		
		System.out.println("connection created");
	}
	
	/*
	Function 1: List_Books_In_Arc
	// lists all books in a particular arc. It should access the books table and arcs table
	Input: Arc_Name, Series_ID
	1. Get all books from the books table with the same arc name and series id
	2. display
	*/
	
	
}
