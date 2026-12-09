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
	
	public boolean markBookCompletedInReadingList(int isbn, String readerName) {
		return false;
	}
	
	
}
