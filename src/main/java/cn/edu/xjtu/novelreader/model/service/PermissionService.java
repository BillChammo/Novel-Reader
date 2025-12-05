package cn.edu.xjtu.novelreader.model.service;

import cn.edu.xjtu.novelreader.model.dao.PermissionDAO;
import cn.edu.xjtu.novelreader.model.domain.Operation;
import cn.edu.xjtu.novelreader.model.domain.Permission;
import cn.edu.xjtu.novelreader.model.domain.Role;

import java.sql.SQLException;
import java.util.Set;

public class PermissionService {
    public Set<Permission> getPermissionByRoleId(int roleId) throws SQLException {
        return PermissionDAO.getPermissionByRoleId(roleId);
    }

    public Set<Permission> getAllPermissions() throws SQLException {
        return PermissionDAO.getAllPermissions();
    }

    public void addPermission(Role role, Operation operation) throws SQLException {
        PermissionDAO.addPermission(role, operation);
    }

    public void deletePermission(Role role, Operation operation) throws SQLException {
        PermissionDAO.deletePermission(role, operation);
    }
}
