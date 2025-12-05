package cn.edu.xjtu.novelreader.model.service;

import cn.edu.xjtu.novelreader.Main;
import cn.edu.xjtu.novelreader.exception.*;
import cn.edu.xjtu.novelreader.model.dao.UserDAO;
import cn.edu.xjtu.novelreader.model.domain.User;
import cn.edu.xjtu.novelreader.utils.AlertUtil;
import javafx.scene.control.Alert;

import java.sql.SQLException;

public class UserService {
    public boolean login(String loginName, String loginPassword) {
        try {
            if (loginName == null || loginName.isEmpty())
                throw new UserNameEmptyException();
            else if (loginPassword == null || loginPassword.isEmpty())
                throw new PasswordEmptyException();
            else {
                loginName = loginName.trim();
                loginPassword = loginPassword.trim();

                try {
                    User user = UserDAO.login(new User(loginName, loginPassword));
                    if (user == null) {
                        AlertUtil.showAlert(Alert.AlertType.WARNING, "用户名或密码出错！");
                        return false;
                    }
                    else {
                        AlertUtil.showAlert(Alert.AlertType
                                .INFORMATION, "登录成功！");
                        Main.setUser(user);
                        return true;
                    }
                } catch (SQLException e) {
                    AlertUtil.showAlert(Alert.AlertType.WARNING, "登录过程出错！");
                }
            }
        } catch (UserNameEmptyException e) {
            e.showWarning();
        } catch (PasswordEmptyException e) {
            e.showWarning();
        }
        return false;
    }

    public void register(User user, String confirmPassword) {
        try {
            if (user.getUserName() == null || user.getUserName().trim().isEmpty())
                throw new UserNameEmptyException();
            if (!UserDAO.isUniqueUserName(user)) throw new UserNameDuplicateException();
            if (user.getUserPassword().length() < 8 || user.getUserPassword().length() > 16)
                throw new PasswordLengthException();
            if (!user.getUserPassword().equals(confirmPassword))
                throw new PasswordInconsistentException();

            UserDAO.register(user);
            AlertUtil.showAlert(Alert.AlertType.INFORMATION, "注册成功！");
        }  catch (UserNameEmptyException e) {
            e.showWarning();
        } catch (SQLException e) {
            AlertUtil.showAlert(Alert.AlertType.WARNING, "出错！");
        } catch (UserNameDuplicateException e) {
            e.showWarning();
        }  catch (PasswordLengthException e) {
            e.showWarning();
        } catch (PasswordInconsistentException e) {
            e.showWarning();
        }
    }

    public void changePassword(User user, String oldPassword, String newPassword, String confirmPassword) {
        try {
            if (oldPassword.equals(newPassword)) throw new PasswordNotChangeException();
            if (!newPassword.equals(confirmPassword)) throw new PasswordInconsistentException();
            user.setUserPassword(newPassword);
            UserDAO.updatePassword(user);
        } catch (PasswordNotChangeException e) {
            e.showWarning();
        } catch (PasswordInconsistentException e) {
            e.showWarning();
        } catch (SQLException e) {
            AlertUtil.showAlert(Alert.AlertType.WARNING, "出错！");
        }
    }
}
