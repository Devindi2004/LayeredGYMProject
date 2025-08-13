package org.example.gymforlayered.dao.custom.impl;

import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dao.custom.SessionDAO;
import org.example.gymforlayered.dto.SessionDTO;
import org.example.gymforlayered.entity.DietPlan;
import org.example.gymforlayered.entity.Session;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SessionDaoImpl implements SessionDAO {
    @Override
    public ArrayList<DietPlan> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.executeQuery("select * from session");
        ArrayList<SessionDTO> sessionDTOS = new ArrayList<>();
        while (resultSet.next()) {
            SessionDTO sessionDTO = new SessionDTO(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5)

            );
            sessionDTOS.add(sessionDTO);
        }
        return sessionDTOS;
    }

    @Override
    public boolean save(Session s) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into session values (?,?,?,?,?)", s.getSessionId(), s.getClassID(), s.getType(), s.getTime(), s.getDate());
    }

    @Override
    public boolean update(Session s) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into session values (?,?,?,?,?)", s.getSessionId(), s.getClassID(), s.getType(), s.getTime(), s.getDate());
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from session where session_id = ?", id);

    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select session_id from session order by session_id DESC limit 1");
        char tableCharactor = 'S';
        if (rs.next()) {
            String lastId = rs.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            return String.format("S%03d", nextIdNumber);
        }
        return tableCharactor + "001";
    }

    @Override
    public Session search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }
}
