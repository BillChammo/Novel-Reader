package cn.edu.xjtu.novelreader.controller;

import cn.edu.xjtu.novelreader.Main;
import cn.edu.xjtu.novelreader.model.dto.BookTimeDTO;
import cn.edu.xjtu.novelreader.model.domain.User;
import cn.edu.xjtu.novelreader.model.service.HistoryService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;


public class HistoryController {
    @FXML
    private TableView<BookTimeDTO> bookTimeDTOTableView;
    @FXML
    private TableColumn<BookTimeDTO, String> bookNameColumn;
    @FXML
    private TableColumn<BookTimeDTO, String> timeColumn;

    private final HistoryService historyService;
    private ObservableList<BookTimeDTO> bookTimeDTOObservableList;

    public HistoryController() {
        historyService = new HistoryService();
    }

    public void initialize() throws SQLException {
        User user = Main.getUser();
        if (user != null) {
            bookTimeDTOObservableList = FXCollections.observableArrayList();
            bookTimeDTOObservableList.addAll(historyService.getHistoryByUserId(user));
            bookNameColumn.setCellValueFactory(new PropertyValueFactory<>("bookName"));
            timeColumn.setCellValueFactory(new PropertyValueFactory<>("readTime"));

            bookTimeDTOTableView.setItems(bookTimeDTOObservableList);
        }
    }
}
