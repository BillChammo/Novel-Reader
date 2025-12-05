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
public class History {
    private int historyId;
    private int historyReaderId;
    private int historyBookId;
    private String historyTime;

    public History(int historyReaderId, int historyBookId, String historyTime) {
        this.historyReaderId = historyReaderId;
        this.historyBookId = historyBookId;
        this.historyTime = historyTime;
    }
}
