package cn.edu.xjtu.novelreader.model.service;

import cn.edu.xjtu.novelreader.model.dao.OperationDAO;
import cn.edu.xjtu.novelreader.model.domain.Operation;

import java.sql.SQLException;

public class OperationService {
    public Operation[] getAllOperations() throws SQLException {
        return OperationDAO.getAllOperations();
    }
}
