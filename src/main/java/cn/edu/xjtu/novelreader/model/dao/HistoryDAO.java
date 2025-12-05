package cn.edu.xjtu.novelreader.model.dao;

import cn.edu.xjtu.novelreader.model.dto.BookTimeDTO;
import cn.edu.xjtu.novelreader.model.domain.User;
import cn.edu.xjtu.novelreader.utils.DatabaseUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HistoryDAO {
    public static List<BookTimeDTO> getHistoryByUserId(User user) throws SQLException {
        String query = "SELECT book.book_id AS book_id, book.book_name AS book_name, history.history_time AS history_time FROM book, history WHERE book.book_id = history.history_book_id AND ? = history.history_reader_id";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, user.getUserId());
            ResultSet resultSet = preparedStatement.executeQuery();
            List<BookTimeDTO> list = new ArrayList<>();
            while (resultSet.next()) {
                BookTimeDTO bookTimeDTO = new BookTimeDTO();
                bookTimeDTO.setBookId(resultSet.getInt("book_id"));
                bookTimeDTO.setBookName(resultSet.getString("book_name"));
                bookTimeDTO.setReadTime(resultSet.getString("history_time"));
                list.add(bookTimeDTO);
            }
            return list;
        }
    }
}
