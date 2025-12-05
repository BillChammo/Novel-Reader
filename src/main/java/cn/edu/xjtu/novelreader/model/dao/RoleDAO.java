package cn.edu.xjtu.novelreader.model.dao;

import cn.edu.xjtu.novelreader.model.domain.Role;
import cn.edu.xjtu.novelreader.model.domain.User;
import cn.edu.xjtu.novelreader.utils.DatabaseUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoleDAO {
    public static Role getRoleByRoleId(int roleId) throws SQLException {
        String query = "SELECT * FROM role WHERE role_id = ?";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, roleId);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) return extractRoleFromResultSet(resultSet);
        }

        return null;
    }

    public static Role[] getAllRoles() throws SQLException {
        String  query = "SELECT * FROM role";
        try (Connection connection = DatabaseUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Role> roles = new ArrayList<>();
            while (resultSet.next()) {
                roles.add(extractRoleFromResultSet(resultSet));
            }
            return roles.toArray(new Role[0]);
        }
    }

    private static Role extractRoleFromResultSet(ResultSet resultSet) throws SQLException {
        Role role = new Role();
        role.setRoleId(resultSet.getInt("role_id"));
        role.setRoleName(resultSet.getString("role_name"));

        return role;
    }
}
