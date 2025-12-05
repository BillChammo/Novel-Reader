package cn.edu.xjtu.novelreader.controller;

import cn.edu.xjtu.novelreader.model.domain.Operation;
import cn.edu.xjtu.novelreader.model.domain.Permission;
import cn.edu.xjtu.novelreader.model.domain.Role;
import cn.edu.xjtu.novelreader.model.service.OperationService;
import cn.edu.xjtu.novelreader.model.service.PermissionService;
import cn.edu.xjtu.novelreader.model.service.RoleService;
import cn.edu.xjtu.novelreader.utils.AlertUtil;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;

public class ManageController {
    @FXML
    private GridPane gridPane;

    private static final int ROWS = 5;
    private static final int COLS = 9;
    private final RoleService roleService;
    private final OperationService operationService;
    private final PermissionService permissionService;
    private Role[] roles;
    private Operation[] operations;
    private final Set<String> checkedPositions;

    public ManageController() {
        roleService = new RoleService();
        operationService = new OperationService();
        permissionService = new PermissionService();
        checkedPositions = new HashSet<>();
    }

    public void initialize() throws SQLException {
        createGridCells();
    }

    private void createGridCells() throws SQLException {
        roles = roleService.getAllRoles();
        operations = operationService.getAllOperations();
        Set<Permission> permissions = permissionService.getAllPermissions();
        for (Permission permission : permissions) {
            String add = permission.getPerOperationId() + "," + permission.getPerRoleId();
            checkedPositions.add(add);
        }
        for (int row = 1; row < ROWS; row++) {
            String name = roles[row - 1].getRoleName();
            VBox headerCell = createHeaderCell(name);
            gridPane.add(headerCell, 0, row);
        }
        for (int col = 1; col < COLS; col++) {
            String name = operations[col - 1].getOperationName();
            VBox headerCell = createHeaderCell(name);
            gridPane.add(headerCell, col, 0);
        }
        VBox headerCell = createHeaderCell("");
        gridPane.add(headerCell, 0, 0);
        for (int row = 1; row < ROWS; row++) {
            for (int col = 1; col < COLS; col++) {
                VBox cellContent = createGridCell(row, col);
                gridPane.add(cellContent, col, row);
            }
        }
    }

    private VBox createGridCell(int row, int col) {
        VBox cell = new VBox(5);
        cell.setStyle("-fx-padding: 10; -fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: #f9f9f9;");
        cell.setPrefSize(80, 80);

        CheckBox checkBox = new CheckBox();
        checkBox.setUserData(row + "," + col);
        if (checkedPositions.contains(col + "," + row))
            checkBox.setSelected(true);

        checkBox.selectedProperty().addListener((_, _, newValue) -> {
            try {
                handleCheckboxSelection(row, col, newValue);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
        cell.getChildren().addAll(checkBox);

        return cell;
    }

    private VBox createHeaderCell(String name) {
        VBox cell = new VBox(5);
        cell.setStyle("-fx-padding: 10; -fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: #f9f9f9;");
        cell.setPrefSize(80, 80);

        Label label = new Label(name);
        cell.getChildren().add(label);
        return cell;
    }

    private void handleCheckboxSelection(int row, int col, boolean selected) throws SQLException {
        if (selected) {
            permissionService.addPermission(roles[row - 1], operations[col - 1]);
            checkedPositions.add(col + "," + row);
        } else {
            permissionService.deletePermission(roles[row - 1], operations[col - 1]);
            checkedPositions.remove(col + "," + row);
        }
        AlertUtil.showAlert(Alert.AlertType.INFORMATION, "设置成功，请重新登录以应用新设置。");
    }
}
