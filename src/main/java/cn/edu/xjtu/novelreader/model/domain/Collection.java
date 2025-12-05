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
public class Collection {
    private String collectionId;
    private int collectorId;
    private int collectedBookId;

    public Collection(int collectorId, int collectedBookId) {
        this.collectorId = collectorId;
        this.collectedBookId = collectedBookId;
    }
}
