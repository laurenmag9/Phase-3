package phase3;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ListBooksInSeries {

    public static List<BookInfo> listBooksInSeries(int seriesId)
            throws SQLException {

        List<BookInfo> books = new ArrayList<>();

        String sql = """
                SELECT Title, ISBN
                FROM BOOK
                WHERE Series_ID = ?
                ORDER BY Date_Published
                """;

        try (Connection connection = LibraryDatabase.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, seriesId);

            try (ResultSet results = statement.executeQuery()) {

                while (results.next()) {
                    books.add(new BookInfo(
                            results.getString("Title"),
                            results.getString("ISBN")
                    ));
                }
            }
        }

        return books;
    }

    public static class BookInfo {

        private final String title;
        private final String isbn;

        public BookInfo(String title, String isbn) {
            this.title = title;
            this.isbn = isbn;
        }

        public String getTitle() {
            return title;
        }

        public String getIsbn() {
            return isbn;
        }
    }
}