package cn.edu.xjtu.novelreader.controller;

import cn.edu.xjtu.novelreader.Main;
import cn.edu.xjtu.novelreader.model.domain.Book;
import cn.edu.xjtu.novelreader.model.domain.User;
import cn.edu.xjtu.novelreader.model.service.CollectionService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class CollectionController {
    @FXML
    private TableView<Book> tableView;
    @FXML
    private TableColumn<Book, Integer> collectedBookName;

    private ObservableList<Book> books;
    private final CollectionService collectionService;

    public CollectionController() {
        collectionService = new CollectionService();
    }

    public void initialize() throws SQLException {
        User user = Main.getUser();
        if (user != null) {
            books = FXCollections.observableArrayList(collectionService.getBooksByUserId(user));
            collectedBookName.setCellValueFactory(new PropertyValueFactory<>("bookName"));
            tableView.setItems(books);
        }
    }
}
