package cn.edu.xjtu.novelreader.model.dao;

import cn.edu.xjtu.novelreader.model.domain.User;
import cn.edu.xjtu.novelreader.utils.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    public static User login(User user) throws SQLException {
        String query = "SELECT * FROM user WHERE user_name = ? and user_password = ?";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, user.getUserName());
            preparedStatement.setString(2, user.getUserPassword());

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) return extractUserFromResultSet(resultSet);
        }

        return null;
    }

    public static boolean isUniqueUserName(User user) throws SQLException {
        String query = "SELECT * FROM user WHERE user_name = ?";

        try (Connection connection = DatabaseUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, user.getUserName());

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) return false;
        }

        return true;
    }

    public static void register(User user) throws SQLException {
        String insert = "INSERT INTO user VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(insert)) {
            preparedStatement.setString(2, user.getUserName());
            preparedStatement.setString(3, user.getUserPassword());
            preparedStatement.setString(4, user.getUserGender().toString());
            preparedStatement.setInt(5, user.getAge());
            preparedStatement.setInt(6, user.getUserRoleId());

            List<User> users = findUsers();
            preparedStatement.setInt(1,  users.size() + 1);
            preparedStatement.executeUpdate();
        }
    }

    private static User extractUserFromResultSet(ResultSet resultSet) throws SQLException {
        User user = new User();
        user.setUserId(resultSet.getInt("user_id"));
        user.setUserName(resultSet.getString("user_name"));
        user.setUserPassword(resultSet.getString("user_password"));
        user.setAge(resultSet.getInt("user_age"));
        user.setUserRoleId(resultSet.getInt("user_role_id"));

        String gender = resultSet.getString("user_gender");
        if (gender != null) user.setUserGender(User.UserGender.fromDes(gender));

        return user;
    }

    public static List<User> findUsers() throws SQLException {
        String query = "SELECT * FROM user";
        try (Connection connection = DatabaseUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            List<User> users = new ArrayList<>();
            while (resultSet.next()) {
                users.add(extractUserFromResultSet(resultSet));
            }
            return users;
        }
    }

    public static void updatePassword(User user) throws SQLException {
        String query = "UPDATE user SET user_password = ? WHERE user_id = ?";
        try (Connection connection = DatabaseUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, user.getUserPassword());
            preparedStatement.setInt(2, user.getUserId());
            preparedStatement.executeUpdate();
        }
    }
}
