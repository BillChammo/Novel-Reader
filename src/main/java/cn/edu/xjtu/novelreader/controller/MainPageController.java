package cn.edu.xjtu.novelreader.controller;


import cn.edu.xjtu.novelreader.Main;
import cn.edu.xjtu.novelreader.MainInterface;
import cn.edu.xjtu.novelreader.model.domain.Permission;
import cn.edu.xjtu.novelreader.model.domain.Role;
import cn.edu.xjtu.novelreader.model.domain.User;
import cn.edu.xjtu.novelreader.model.service.PermissionService;
import cn.edu.xjtu.novelreader.model.service.RoleService;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import lombok.Getter;
import lombok.Setter;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class MainPageController implements MainInterface {
    @FXML
    private Label welcomeLabel;
    @FXML
    private Label datetimeLabel;
    @FXML
    private Button exitButton;
    @FXML
    private TreeView<String> treeView;
    @Getter
    private User user;
    @Getter
    private RoleService roleService;
    @Getter
    private PermissionService permissionService;
    @Getter
    private Role role;
    @Setter
    private Main mainApp;
    @Getter
    private Set<Permission> permissions;
    @FXML
    private AnchorPane mainPane;

    public MainPageController() throws SQLException {
        user = Main.getUser();
        if (user != null) {
            roleService = new RoleService();
            role = roleService.getRoleById(user.getUserRoleId());
            permissionService = new PermissionService();
            permissions = permissionService.getPermissionByRoleId(role.getRoleId());
        }
    }

    public void initialize() {
        welcomeLabel.setText("欢迎" + role.getRoleName() + user.getUserName());
        datetimeLabel.setText("今天是" + LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        exitButton.addEventHandler(MouseEvent.MOUSE_CLICKED, _ -> {
            user = null;
            Main.setUser(null);
            if (mainApp != null) mainApp.showLoginScene();
        });
        TreeItem<String> root = new TreeItem<>("页面");
        root.setExpanded(true);
        ArrayList<TreeItem<String>> allItems = new ArrayList<>();
        for (Permission permission : permissions) {
            if (permission.getPerOperationId() <= 7)
                allItems.add(new TreeItem<>(permission.getPermissionName()));
        }
        treeView.setRoot(root);
        root.getChildren().addAll(allItems);
        try {
            changeInternalScene("/cn/edu/xjtu" +
                    "/novelreader/homepage-view.fxml");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void changeInternalScene(String fxml) throws Exception {
        ObservableList<Node> children = mainPane.getChildren();
        children.clear();
        children.add(FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxml))));
    }

    public void treeViewClicked() {
        try {
            TreeItem<String> selectedItem = treeView.getSelectionModel().getSelectedItem();

            String pagePath = switch (selectedItem.getValue()) {
                case "首页", "页面" -> "/cn/edu/xjtu/novelreader/homepage-view.fxml";
                case "历史" -> "/cn/edu/xjtu/novelreader/history-view.fxml";
                case "收藏" -> "/cn/edu/xjtu/novelreader/collection-view.fxml";
                case "提交" -> "/cn/edu/xjtu/novelreader/submit-view.fxml";
                case "审核" -> "/cn/edu/xjtu/novelreader/check-view.fxml";
                case "个人" -> "/cn/edu/xjtu/novelreader/individual-view.fxml";
                case "管理" -> "/cn/edu/xjtu/novelreader/manage-view.fxml";
                default -> throw new IllegalStateException("Unexpected value: " + selectedItem.getValue());
            };

            changeInternalScene(pagePath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
