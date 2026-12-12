package controller;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;
import java.util.function.Supplier;

import model.BookInfo;
import model.Model;
import view.View;

public class Controller {
	private Model model;
	private View view;
	private Scanner scanner;
	
	public Controller(Model model, View view) {
		this.model = model;
		this.view = view;
		this.scanner = new Scanner(System.in);
	}
	
	private int promptUntilValidInt(String prompt, String errorMsg, Supplier<Integer> supplier, Predicate<Integer> predicate) {
		System.out.print(prompt);
		int result = supplier.get();
		while (!predicate.test(result)) {
			System.out.println(errorMsg);
			System.out.print(prompt);
			result = supplier.get();
		}
		return result;
	}

	private int defaultIfNextIntThrows(int defaultVal) {
		try {
			int result = scanner.nextInt();
			scanner.nextLine();
			return result;
		} catch (Exception e) {
			scanner.nextLine();
			return defaultVal;
		}
	}
	
	private String nextLineNullIfThrows() {
		try {
			return scanner.nextLine();
		} catch (Exception e) {
			return null;
		}
	}
	
	private String promptUntilValidString(String prompt, String errorMsg, Supplier<String> supplier, Predicate<String> predicate) {
		System.out.print(prompt);
		String result = supplier.get();
		while (!predicate.test(result)) {
			System.out.println(errorMsg);
			System.out.print(prompt);
			result = supplier.get();
		}
		return result;
	}
	
	private void displaySQLException(String operation, SQLException e) {
		String errorMsg = "SQL had error: " + e.getMessage() + "\nVerify that the SQL server is running, the tables are created and the login info is correct.";
		view.displayStatusMessage(operation, false, errorMsg);
	}
	
	private void listBooksInSeries() {
		int seriesId = promptUntilValidInt("Enter series id> ", "Please enter an integer", () -> defaultIfNextIntThrows(-1), (x) -> x >= 0);
		try {
			List<BookInfo> list = model.listBooksInSeries(seriesId);
			view.displayBookInfoList(list);
		} catch (SQLException e) {
			displaySQLException("listBooksInSeries", e);
		}
	}
	
	private String getISBN() {
		String isbn = promptUntilValidString("Enter ISBN (13 chars max)> ", "ISBN too long", this::nextLineNullIfThrows, (s) -> s != null && s.length() <= 13);
		return isbn;
	}
	
	private void markBookCompletedInReadingList() {
		String isbn = getISBN();
		String readerName = promptUntilValidString("Enter reader name (100 chars max)> ", "Reader name too long", this::nextLineNullIfThrows, (s) -> s != null && s.length() <= 100);
		String listName = promptUntilValidString("Enter list name (100 chars max)> ", "List name too long", this::nextLineNullIfThrows, (s) -> s != null && s.length() <= 100);
		try {
			boolean success = model.markBookCompletedInReadingList(isbn, readerName, listName);
			view.displayStatusMessage("markBookCompletedInReadingList", success);
		} catch (SQLException e) {
			displaySQLException("markBookCompletedInReadingList", e);
		}
	}
	
	private void findPreviousBook() {
		String isbn = getISBN();
		try {
			BookInfo info = model.findPreviousBook(isbn);
			if (info == null) {
				view.displayStatusMessage("findPreviousBook", true, "No previous book.");
				return;
			}
			view.displayBookInfo(info);
		} catch (SQLException e) {
			displaySQLException("findPreviousBook", e);
		}
	}
	
	private boolean executeAction(int choice) {
		switch (choice) {
		case 1:
			listBooksInSeries();
			return true;
		case 2:
			markBookCompletedInReadingList();
			return true;
		case 3:
			findPreviousBook();
			return true;
		case 4:
		default:
			return false;
		}
	}
	
	public boolean promptUser() {
		final String prompt = "1) List books in series\n" +
				"2) Mark book completed in reading list\n" +
				"3) Find previous book\n" +
				"4) Quit\n" +
				"> ";
		
		final String errorMsg = "Please enter 1, 2, 3 or 4.";
		return executeAction(promptUntilValidInt(
				prompt, 
				errorMsg, 
				() -> defaultIfNextIntThrows(0),
				(choice) -> choice >= 1 && choice <= 4));
	}
}
