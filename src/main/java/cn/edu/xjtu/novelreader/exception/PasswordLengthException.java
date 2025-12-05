package cn.edu.xjtu.novelreader.exception;

import cn.edu.xjtu.novelreader.utils.AlertUtil;
import javafx.scene.control.Alert;

public class PasswordLengthException extends RuntimeException {
    public PasswordLengthException(String message) {
        super(message);
    }
    public PasswordLengthException() {}

    public void showWarning() {
        AlertUtil.showAlert(Alert.AlertType.WARNING, "密码长度应在 8 - 16 个字符之间");
    }
}
