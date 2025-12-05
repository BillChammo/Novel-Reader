package cn.edu.xjtu.novelreader.model.dao;

import cn.edu.xjtu.novelreader.model.domain.Book;
import cn.edu.xjtu.novelreader.model.domain.User;
import cn.edu.xjtu.novelreader.utils.DatabaseUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CollectionDAO {
    public static List<Book> getBooksByUserId(User user) throws SQLException {
        String query = "SELECT book.book_id AS book_id, book.book_name AS book_name FROM book, collection WHERE book.book_id = collection.collected_book_id AND ? = collection.collector_id";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, user.getUserId());

            ResultSet resultSet = preparedStatement.executeQuery();
            List<Book> books = new ArrayList<>();
            while (resultSet.next()) {
                Book book = new Book();
                book.setBookId(resultSet.getInt("book_id"));
                book.setBookName(resultSet.getString("book_name"));
                books.add(book);
            }

            return books;
        }
    }
}
