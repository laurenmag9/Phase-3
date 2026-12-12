package view;

import java.util.List;

import model.BookInfo;

public class View {
	public void displayBookInfo(BookInfo info) {
		System.out.println(info.getIsbn() + ": " + info.getTitle());
	}
	
	public void displayBookInfoList(List<BookInfo> list) {
		for (BookInfo info : list) {
			displayBookInfo(info);
		}
	}
	
	public void displayStatusMessage(String operation, boolean success) {
		displayStatusMessage(operation, success, "");
	}
	
	public void displayStatusMessage(String operation, boolean success, String reason) {
		if (success) {
			System.out.println(operation + ": Success!");
		} else {
			System.out.println(operation + ": Failed :(");
		}
		System.out.println(reason);
	}
}
