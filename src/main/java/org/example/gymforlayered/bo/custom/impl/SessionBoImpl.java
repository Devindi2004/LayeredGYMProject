package org.example.gymforlayered.bo.custom.impl;

import org.example.gymforlayered.bo.custom.SessionBO;
import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dto.SessionDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SessionBoImpl implements SessionBO {
    @Override
    public ArrayList<SessionDTO> getAllSession() throws SQLException, ClassNotFoundException {
        return (ArrayList<SessionDTO>) SQLUtil.executeQuery("select * from session");
    }

    @Override
    public String getNextId() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select session_id from session order by session_id DESC limit 1");
        char tableCharactor = 'S';
        if (rs.next()) {
            String lastId = rs.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            return String.format("S%03d", nextIdNumber);
        }
        return tableCharactor + "001";    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from session where session_id = ?", id);
    }

    @Override
    public boolean save(SessionDTO sessionDTO) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into session values (?,?,?,?,?)", sessionDTO.getSessionId(), sessionDTO.getClassID(), sessionDTO.getTime(), sessionDTO.getType(), sessionDTO.getDate());
    }

    @Override
    public boolean update(SessionDTO sessionDTO) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into session values (?,?,?,?,?)", sessionDTO.getSessionId(), sessionDTO.getClassID(), sessionDTO.getTime(), sessionDTO.getType(), sessionDTO.getDate());
    }
}
