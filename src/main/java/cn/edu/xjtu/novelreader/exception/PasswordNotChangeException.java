package cn.edu.xjtu.novelreader.exception;

import cn.edu.xjtu.novelreader.utils.AlertUtil;
import javafx.scene.control.Alert;

public class PasswordNotChangeException extends RuntimeException {
    public PasswordNotChangeException(String message) {
        super(message);
    }

    public PasswordNotChangeException() {

    }

    public void showWarning() {
        AlertUtil.showAlert(Alert.AlertType.WARNING, "新密码与原密码一致！");
    }
}
