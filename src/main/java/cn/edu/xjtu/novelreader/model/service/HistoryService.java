package cn.edu.xjtu.novelreader.model.service;

import cn.edu.xjtu.novelreader.model.dto.BookTimeDTO;
import cn.edu.xjtu.novelreader.model.dao.HistoryDAO;
import cn.edu.xjtu.novelreader.model.domain.User;

import java.sql.SQLException;
import java.util.List;

public class HistoryService {
    public List<BookTimeDTO> getHistoryByUserId(User user) throws SQLException {
        return HistoryDAO.getHistoryByUserId(user);
    }
}
