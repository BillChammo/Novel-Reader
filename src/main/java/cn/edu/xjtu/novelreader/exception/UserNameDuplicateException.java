package cn.edu.xjtu.novelreader.exception;

import cn.edu.xjtu.novelreader.utils.AlertUtil;
import javafx.scene.control.Alert;

public class UserNameDuplicateException extends RuntimeException {
    public UserNameDuplicateException(String message) {
        super(message);
    }

    public UserNameDuplicateException() {
    }

    public void showWarning() {
        AlertUtil.showAlert(Alert.AlertType.WARNING, "用户名已被注册！");
    }
}
