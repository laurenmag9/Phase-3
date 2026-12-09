package view;

import java.util.List;

import model.BookInfo;

public class View {
	public void displayBookInfoList(List<BookInfo> list) {
		for (BookInfo info : list) {
			System.out.println(info.getIsbn() + ": " + info.getTitle());
		}
	}
	
	public void displayStatusMessage(String operation, boolean success) {
		if (success) {
			System.out.println(operation + ": Success!");
		} else {
			System.out.println(operation + ": Failed :(");
		}
	}
}
