package cn.edu.xjtu.novelreader.model.dao;

import cn.edu.xjtu.novelreader.model.domain.Operation;
import cn.edu.xjtu.novelreader.model.domain.Role;
import cn.edu.xjtu.novelreader.utils.DatabaseUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OperationDAO {
    public static Operation[] getAllOperations() throws SQLException {
        String  query = "SELECT * FROM operation";
        try (Connection connection = DatabaseUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Operation> operations = new ArrayList<>();
            while (resultSet.next()) {
                operations.add(extractOperationFromResultSet(resultSet));
            }
            return operations.toArray(new Operation[0]);
        }
    }

    private static Operation extractOperationFromResultSet(ResultSet resultSet) throws SQLException {
        Operation operation = new Operation();
        operation.setOperationId(resultSet.getInt("operation_id"));
        operation.setOperationName(resultSet.getString("operation_name"));

        return operation;
    }
}
