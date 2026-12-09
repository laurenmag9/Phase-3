package main;

import java.sql.*;
import java.util.List;

import model.BookInfo;
import model.Model;
import view.View;

public class Main {
	public static void main(String[] args) {
		String url = "jdbc:mariadb://localhost:3306/3380_DB";
		String user = "3380user";
		String password = "3380";
		
		View view = new View();
		
		Model model = new Model(url, user, password);
		
		try {
			List<BookInfo> list = model.listBooksInSeries(101);
			view.displayBookInfoList(list);
			view.displayStatusMessage("list books in series", true);
		} catch (SQLException e) {
			view.displayStatusMessage("list books in series", false);
		}
	}
}
