package cn.edu.xjtu.novelreader;

import cn.edu.xjtu.novelreader.controller.LoginController;
import cn.edu.xjtu.novelreader.controller.MainPageController;
import cn.edu.xjtu.novelreader.controller.RegisterController;
import cn.edu.xjtu.novelreader.model.domain.User;
import cn.edu.xjtu.novelreader.utils.AlertUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;

public class Main extends Application {
    @Getter
    @Setter
    private static User user;
    private Stage primaryStage;
    private Scene loginScene;
    private Scene registerScene;
    private Scene mainPageScene;

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) throws IOException {
        this.primaryStage = stage;
        this.primaryStage.setTitle("登录");
        showLoginScene();
        primaryStage.show();
    }

    public void initLoginScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("login-view.fxml"));
        Parent root = loader.load();

        LoginController controller = loader.getController();
        controller.setMainApp(this);

        loginScene = new Scene(root);
    }

    public void initRegisterScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("register-view.fxml"));
        Parent root = loader.load();

        RegisterController controller = loader.getController();
        controller.setMainApp(this);

        registerScene = new Scene(root);
    }

    public void showLoginScene() {
        try {
            initLoginScene();
        } catch (IOException e) {
            AlertUtil.showAlert(Alert.AlertType.WARNING, "出错！");
        }
        primaryStage.setScene(loginScene);
        primaryStage.setTitle("登录");
    }

    public void showRegisterScene() {
        try {
            initRegisterScene();
        } catch (IOException e) {
            AlertUtil.showAlert(Alert.AlertType.WARNING, "出错！");
        }
        primaryStage.setScene(registerScene);
        primaryStage.setTitle("注册");
    }

    public void initMainPageScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("main-page-view.fxml"));
        Parent root = loader.load();

        MainPageController controller = loader.getController();
        controller.setMainApp(this);

        mainPageScene = new Scene(root);
    }
    public void showMainPageScene() {
        try {
            initMainPageScene();
        } catch (Exception e) {
            AlertUtil.showAlert(Alert.AlertType.WARNING, "出错！");
        }
        primaryStage.setScene(mainPageScene);
        primaryStage.setTitle("主页");
    }
}