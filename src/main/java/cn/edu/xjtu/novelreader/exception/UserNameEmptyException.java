package cn.edu.xjtu.novelreader.exception;

import cn.edu.xjtu.novelreader.utils.AlertUtil;
import javafx.scene.control.Alert;

public class UserNameEmptyException extends RuntimeException {
    public UserNameEmptyException(String message) {
        super(message);
    }

    public UserNameEmptyException() {
    }

    public void showWarning() {
        AlertUtil.showAlert(Alert.AlertType.WARNING, "用户名不能为空");
    }
}
