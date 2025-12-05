package cn.edu.xjtu.novelreader.controller;

import cn.edu.xjtu.novelreader.Main;
import cn.edu.xjtu.novelreader.model.dao.PermissionDAO;
import cn.edu.xjtu.novelreader.model.dao.RoleDAO;
import cn.edu.xjtu.novelreader.model.domain.User;
import cn.edu.xjtu.novelreader.model.service.UserService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.sql.SQLException;
import java.util.Objects;
import java.util.Set;

public class IndividualController {
    @FXML
    private Label userNameLabel;
    @FXML
    private Label genderLabel;
    @FXML
    private Label ageLabel;
    @FXML
    private Label roleLabel;
    @FXML
    private Button changePasswordButton;
    @FXML
    private Button editRoleButton;
    @FXML
    private PasswordField passwordField;
    @FXML
    private PasswordField confirmPasswordField;
    @FXML
    private Button confirmButton;
    @FXML
    private Button cancelButton;

    private User user;
    private final UserService userService;

    public IndividualController() {
        userService = new UserService();
    }

    public void initialize() throws SQLException {
        user = Main.getUser();
        passwordField.setEditable(false);
        confirmPasswordField.setEditable(false);
        confirmButton.setDisable(true);
        cancelButton.setDisable(true);
        if (user != null) {
            Set<String> permissionNames = PermissionDAO.getPermissionNameByRoleId(user.getUserRoleId());
            userNameLabel.setText(user.getUserName());
            genderLabel.setText(user.getUserGender().getDes());
            ageLabel.setText(user.getAge() + "");
            roleLabel.setText(Objects.requireNonNull(RoleDAO.getRoleByRoleId(user.getUserRoleId())).getRoleName());
            if (!permissionNames.contains("编辑身份")) {
                editRoleButton.setDisable(true);
                editRoleButton.setVisible(false);
            } else {
                editRoleButton.setDisable(false);
                editRoleButton.setVisible(true);
            }
        }
        changePasswordButton.addEventHandler(MouseEvent.MOUSE_CLICKED, _ -> {
            passwordField.setEditable(true);
            confirmPasswordField.setEditable(true);
            confirmButton.setDisable(false);
            cancelButton.setDisable(false);
        });
        cancelButton.addEventHandler(MouseEvent.MOUSE_CLICKED, _ -> {
            passwordField.clear();
            confirmPasswordField.clear();
            passwordField.setEditable(false);
            confirmPasswordField.setEditable(false);
            confirmButton.setDisable(true);
            cancelButton.setDisable(true);
        });
        confirmButton.addEventHandler(MouseEvent.MOUSE_CLICKED, _ -> userService.changePassword(user, user.getUserPassword(), passwordField.getText(), confirmPasswordField.getText()));

//        editRoleButton.setOnAction(_ -> {
//
//        });
    }
}
