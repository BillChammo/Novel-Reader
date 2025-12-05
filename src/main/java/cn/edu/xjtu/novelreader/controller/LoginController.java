package cn.edu.xjtu.novelreader.controller;

import cn.edu.xjtu.novelreader.Main;
import cn.edu.xjtu.novelreader.MainInterface;
import cn.edu.xjtu.novelreader.model.service.UserService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import lombok.Setter;

public class LoginController implements MainInterface {
    @FXML
    private TextField loginNameTextField;
    @FXML
    private PasswordField loginPasswordTextField;
    @FXML
    private Button loginButton;
    @FXML
    private Hyperlink gotoRegisterHyperlink;
    @Setter
    private Main mainApp;
    private final UserService userService;

    public LoginController() {
        userService = new UserService();
    }

    public void initialize() {
        loginButton.addEventHandler(MouseEvent.MOUSE_CLICKED, _ -> {
            String loginName = loginNameTextField.getText();
            String loginPassword = loginPasswordTextField.getText();
            boolean login = userService.login(loginName, loginPassword);
            if (login && mainApp != null) mainApp.showMainPageScene();
        });

        gotoRegisterHyperlink.setOnAction(_ -> {
            if (mainApp != null) mainApp.showRegisterScene();
        });
    }
}
