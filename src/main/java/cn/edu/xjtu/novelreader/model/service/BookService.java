package cn.edu.xjtu.novelreader.model.service;

import cn.edu.xjtu.novelreader.model.dao.BookDAO;
import cn.edu.xjtu.novelreader.model.dao.RoleDAO;
import cn.edu.xjtu.novelreader.model.domain.Book;
import cn.edu.xjtu.novelreader.model.domain.Role;

import java.sql.SQLException;
import java.util.List;

public class BookService {
    public List<Book> getCheckedBooks() throws SQLException {
        return BookDAO.getCheckedBooks();
    }

    public List<Book> getAllBooks() throws SQLException {
        return BookDAO.getAllBooks();
    }
}
