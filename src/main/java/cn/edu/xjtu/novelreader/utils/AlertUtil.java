package cn.edu.xjtu.novelreader.utils;

import javafx.scene.control.Alert;

public class AlertUtil {
    public static void showAlert(Alert.AlertType type, String msg) {
        Alert alert = new Alert(type);
        alert.setContentText(msg);
        alert.setTitle("错误");
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
