package cn.edu.xjtu.novelreader.model.dto;

import cn.edu.xjtu.novelreader.model.domain.Book;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class BookTimeDTO extends Book {
    private String readTime;
}
