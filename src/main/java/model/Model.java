package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class Model {
	private String url;
	private String user;
	private String password;
	
	private Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url, user, password);
	}
	
	public Model(String url, String user, String password) {
		this.url = url;
		this.user = user;
		this.password = password;
	}
	
	public List<BookInfo> listBooksInSeries(int seriesId) throws SQLException {
		String sql = "SELECT Title, ISBN FROM BOOK WHERE Series_ID = ? ORDER BY Date_Published;";
		List<BookInfo> books = new ArrayList<>();
		
		try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, seriesId);
			
			try (ResultSet results = statement.executeQuery()) {
				while (results.next()) {
					books.add(new BookInfo(results.getString("Title"), results.getString("ISBN")));
				}
			}
		}
		return books;
	}
	
	public boolean markBookCompletedInReadingList(String isbn, String readerName, String listName) throws SQLException {
		try (Connection connection = getConnection(); ) {
			String removeFromPlanning = "DELETE FROM READING_LIST_PLANNING WHERE Planned_Book_ISBN = ? AND Containing_List_Reader_Name = ? AND Containing_List_Name = ?";
			try (PreparedStatement removeStatement = connection.prepareStatement(removeFromPlanning)) {
				removeStatement.setString(1,  isbn);
				removeStatement.setString(2, readerName);
				removeStatement.setString(3, listName);
			
				if (removeStatement.executeUpdate() != 1) {
					return false;
				}
			}
			
			String addToCompleted = "INSERT INTO READING_LIST_PLANNING (Planned_Book_ISBN, Containing_List_Name, Containing_List_Reader_Name) VALUES (?, ?, ?);";
			try (PreparedStatement addStatement = connection.prepareStatement(addToCompleted)) {
				addStatement.setString(1, isbn);
				addStatement.setString(2, readerName);
				addStatement.setString(3, listName);
				
				return addStatement.executeUpdate() == 1;
			}
		}
	}
	
	public BookInfo findPreviousBook(String isbn) throws SQLException {
		String sql = "SELECT previous.Title, previous.ISBN " +
					"FROM BOOK as current " +
					"JOIN BOOK as previous " + 
					"ON current.Previous_Book_ISBN = previous.ISBN " +
					"WHERE current.ISBN = ?;";
		
		try (Connection connection = getConnection(); 
				PreparedStatement statement = connection.prepareStatement(sql)) {
					
					statement.setString(1, isbn);
					
					try (ResultSet results = statement.executeQuery()) {
						if (results.next()) {
							return new BookInfo(
									results.getString("Title"),
									results.getString("ISBN")	
							);
						}
					}
				}
		
		return null;
	}
	
}