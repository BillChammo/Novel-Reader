package cn.edu.xjtu.novelreader.model.service;

import cn.edu.xjtu.novelreader.model.dao.CollectionDAO;
import cn.edu.xjtu.novelreader.model.domain.Book;
import cn.edu.xjtu.novelreader.model.domain.User;

import java.sql.SQLException;
import java.util.List;

public class CollectionService {
    public List<Book> getBooksByUserId(User user) throws SQLException {
        return CollectionDAO.getBooksByUserId(user);
    }
}
