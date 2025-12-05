package cn.edu.xjtu.novelreader.model.domain;

import lombok.*;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Book {
    private int bookId;
    private String bookName;
    private int bookAuthorId;
    private String bookContent;
    private String bookIntroduction;
    private int bookCheckerId;
    private CheckStatus bookCheckStatus;

    public enum CheckStatus {
        PASSED(1, "已通过"),
        REJECTED(2, "未通过"),
        CHECKING(3, "审核中"),
        UNCHECKING(4, "未审核");

        @Getter
        private final int code;
        @Getter
        private final String des;

        CheckStatus(int code, String des) {
            this.code = code;
            this.des = des;
        }

        public static Book.CheckStatus fromCode(int code) {
            for (Book.CheckStatus status : values()) {
                if (status.code == code) {
                    return status;
                }
            }
            return null;
        }

        public static Book.CheckStatus fromDes(String des) {
            try {
                return Book.CheckStatus.valueOf(des.toUpperCase());
            } catch (IllegalArgumentException e) {
                return null;
            }
        }
    }

    public Book(String bookName, int bookAuthorId, String bookContent, String bookIntroduction) {
        this.bookName = bookName;
        this.bookAuthorId = bookAuthorId;
        this.bookContent = bookContent;
        this.bookIntroduction = bookIntroduction;
        this.bookCheckStatus = CheckStatus.UNCHECKING;
    }
}
