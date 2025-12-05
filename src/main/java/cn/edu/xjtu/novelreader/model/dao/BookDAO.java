package cn.edu.xjtu.novelreader.model.dao;

import cn.edu.xjtu.novelreader.model.domain.Book;
import cn.edu.xjtu.novelreader.utils.DatabaseUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {
    public static List<Book> getCheckedBooks() throws SQLException {
        String query = "SELECT * FROM book WHERE book_check_status = 'PASSED'";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Book> books = new ArrayList<>();
            while (resultSet.next()) {
                Book book = new Book();
                book.setBookId(resultSet.getInt("book_id"));
                book.setBookName(resultSet.getString("book_name"));
                book.setBookContent(resultSet.getString("book_content"));
                book.setBookIntroduction(resultSet.getString("book_introduction"));
                book.setBookCheckStatus(Book.CheckStatus.PASSED);
                books.add(book);
            }
            return books;
        }
    }

    public static List<Book> getAllBooks() throws SQLException {
        String query = "SELECT * FROM book";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Book> books = new ArrayList<>();
            while (resultSet.next()) {
                Book book = new Book();
                book.setBookId(resultSet.getInt("book_id"));
                book.setBookName(resultSet.getString("book_name"));
                book.setBookIntroduction(resultSet.getString("book_introduction"));
                book.setBookContent(resultSet.getString("book_content"));
                book.setBookCheckStatus(Book.CheckStatus.fromDes(resultSet.getString("book_check_status")));
                books.add(book);
            }
            return books;
        }
    }
}
