package cn.edu.xjtu.novelreader.exception;

import cn.edu.xjtu.novelreader.utils.AlertUtil;
import javafx.scene.control.Alert;

public class PasswordEmptyException extends RuntimeException {
    public PasswordEmptyException(String message) {
        super(message);
    }
    public PasswordEmptyException() {}

    public void showWarning() {
        AlertUtil.showAlert(Alert.AlertType.WARNING, "密码不能为空！");
    }
}
