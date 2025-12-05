package cn.edu.xjtu.novelreader.model.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Permission {
    private int permissionId;
    private int perOperationId;
    private int perRoleId;
    private String permissionName;

    public Permission(int perOperationId, int perRoleId) {
        this.perOperationId = perOperationId;
        this.perRoleId = perRoleId;
    }
}
