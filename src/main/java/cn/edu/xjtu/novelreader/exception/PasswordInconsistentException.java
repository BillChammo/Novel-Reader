package cn.edu.xjtu.novelreader.exception;

import cn.edu.xjtu.novelreader.utils.AlertUtil;
import javafx.scene.control.Alert;

public class PasswordInconsistentException extends RuntimeException {
    public PasswordInconsistentException(String message) {
        super(message);
    }
    public PasswordInconsistentException() {}

    public void showWarning() {
        AlertUtil.showAlert(Alert.AlertType.WARNING, "两次输入密码不一致！");
    }
}
