package cn.edu.xjtu.novelreader.model.service;

import cn.edu.xjtu.novelreader.model.dao.RoleDAO;
import cn.edu.xjtu.novelreader.model.domain.Role;

import java.sql.SQLException;

public class RoleService {
    public Role getRoleById(int roleId) throws SQLException {
        return RoleDAO.getRoleByRoleId(roleId);
    }

    public Role[] getAllRoles() throws SQLException {
        return RoleDAO.getAllRoles();
    }
}
