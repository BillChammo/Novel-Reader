package cn.edu.xjtu.novelreader.controller;

import cn.edu.xjtu.novelreader.Main;
import cn.edu.xjtu.novelreader.model.domain.Book;
import cn.edu.xjtu.novelreader.model.domain.User;
import cn.edu.xjtu.novelreader.model.service.BookService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.List;

public class HomepageController {
    @FXML
    private TableView<Book> tableView;
    @FXML
    private TableColumn<Book, Hyperlink> bookNameColumn;
    @FXML
    private TableColumn<Book, String> introductionColumn;
    @FXML
    private TableColumn<Book, String> checkStatusColumn;

    private ObservableList<Book> books;
    private User user;
    private BookService bookService;

    public void initialize() throws SQLException {
        user = Main.getUser();
        if (user != null) {
            int roleId = user.getUserRoleId();
            bookService = new BookService();
            books = FXCollections.observableArrayList();
            bookNameColumn.setCellValueFactory(new PropertyValueFactory<>("bookName"));
            introductionColumn.setCellValueFactory(new PropertyValueFactory<>("bookIntroduction"));
            checkStatusColumn.setCellValueFactory(new PropertyValueFactory<>("bookCheckStatus"));
            if (roleId >= 3) {
                checkStatusColumn.setVisible(false);
                books.addAll(bookService.getCheckedBooks());
            } else {
                checkStatusColumn.setVisible(true);
                books.addAll(bookService.getAllBooks());
            }
            tableView.setItems(books);
        }
    }
}
