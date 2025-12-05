package cn.edu.xjtu.novelreader.model.dao;

import cn.edu.xjtu.novelreader.model.domain.Operation;
import cn.edu.xjtu.novelreader.model.domain.Permission;
import cn.edu.xjtu.novelreader.model.domain.Role;
import cn.edu.xjtu.novelreader.utils.DatabaseUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class PermissionDAO {
    public static Set<Permission> getPermissionByRoleId(int roleId) throws SQLException {
        String query = "SELECT * FROM permission WHERE per_role_id = ?";

        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, roleId);

            ResultSet resultSet = preparedStatement.executeQuery();
            return  extractPermissionFromResultSet(resultSet);
        }
    }

    public static Set<String> getPermissionNameByRoleId(int roleId) throws SQLException {
        String query = "SELECT permission_name FROM permission WHERE per_role_id = ?";
        try (Connection connection = DatabaseUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, roleId);
            ResultSet resultSet = preparedStatement.executeQuery();
            Set<String> permissionNames = new HashSet<>();
            while (resultSet.next())
                permissionNames.add(resultSet.getString("permission_name"));
            return permissionNames;
        }
    }

    public static Set<Permission> getAllPermissions() throws  SQLException {
        String  query = "SELECT * FROM permission";
        try (Connection connection = DatabaseUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            return extractPermissionFromResultSet(resultSet);
        }
    }

    private static Set<Permission> extractPermissionFromResultSet(ResultSet resultSet) throws SQLException {
        Set<Permission> permissions = new HashSet<>();
        while (resultSet.next()) {
            Permission permission = new Permission();
            permission.setPermissionId(resultSet.getInt("permission_id"));
            permission.setPermissionName(resultSet.getString("permission_name"));
            permission.setPerRoleId(resultSet.getInt("per_role_id"));
            permission.setPerOperationId(resultSet.getInt("per_operation_id"));
            permissions.add(permission);
        }
        return permissions;
    }

    public static void addPermission(Role role, Operation operation) throws SQLException {
        String insert = "INSERT INTO permission(permission_name, per_role_id, per_operation_id) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(insert)) {
            preparedStatement.setString(1, operation.getOperationName());
            preparedStatement.setInt(2, role.getRoleId());
            preparedStatement.setInt(3, operation.getOperationId());
            preparedStatement.executeUpdate();
        }
    }

    public static void deletePermission(Role role, Operation operation) throws SQLException {
        String delete = "DELETE FROM permission WHERE per_role_id = ? AND per_operation_id = ?";
        try (Connection connection = DatabaseUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(delete)) {
            preparedStatement.setInt(1, role.getRoleId());
            preparedStatement.setInt(2, operation.getOperationId());
            preparedStatement.executeUpdate();
        }
    }
}
