package cn.edu.xjtu.novelreader.controller;

import cn.edu.xjtu.novelreader.MainInterface;
import cn.edu.xjtu.novelreader.Main;
import cn.edu.xjtu.novelreader.model.domain.User;
import cn.edu.xjtu.novelreader.model.service.UserService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

public class RegisterController implements MainInterface {
    @FXML
    private TextField userNameTextField;
    @FXML
    private ComboBox<String> genderComboBox;
    @FXML
    private TextField ageTextField;
    @FXML
    private ComboBox<String> roleComboBox;
    @FXML
    private PasswordField passwordField;
    @FXML
    private PasswordField confirmPasswordField;
    @FXML
    private Button registerButton;
    @FXML
    private Hyperlink gotoLoginHyperlink;
    @Setter
    private Main mainApp;
    private final UserService userService;

    private final Map<String, Integer> genderCodeMap = new HashMap<>();
    private final Map<String, Integer> roleCodeMap = new HashMap<>();

    public RegisterController() {
        genderCodeMap.put("男", 1);
        genderCodeMap.put("女", 2);
        genderCodeMap.put("未知", -1);

        String[] roles = {"系统管理员", "图书审核员", "作者", "读者"};
        for (int i = 1; i <= 4; i++) roleCodeMap.put(roles[i - 1], i);

        userService = new UserService();
    }

    public void initialize() {
        genderComboBox.getItems().addAll("男", "女", "未知");
        genderComboBox.getSelectionModel().select(2);
        roleComboBox.getItems().addAll("系统管理员", "图书审核员", "作者", "读者");
        roleComboBox.getSelectionModel().select(3);
        ageTextField.setText("0");

        registerButton.setOnAction(_ -> {
            User user = new User();
            user.setUserName(userNameTextField.getText());
            user.setUserPassword(passwordField.getText());
            user.setUserGender(User.UserGender.fromCode(genderCodeMap.get(genderComboBox.getSelectionModel().getSelectedItem())));
            user.setAge(Integer.parseInt(ageTextField.getText()));
            user.setUserRoleId(roleCodeMap.get(roleComboBox.getSelectionModel().getSelectedItem()));
            userService.register(user, confirmPasswordField.getText());

            backToLoginScene();
        });

        gotoLoginHyperlink.setOnAction(_ -> backToLoginScene());
    }

    public void backToLoginScene() {
        if (mainApp != null) mainApp.showLoginScene();
    }


}
