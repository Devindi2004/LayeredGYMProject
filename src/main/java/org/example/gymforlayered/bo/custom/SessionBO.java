package org.example.gymforlayered.bo.custom;

import org.example.gymforlayered.bo.SuperBO;
import org.example.gymforlayered.dto.SessionDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface SessionBO extends SuperBO {
    ArrayList<SessionDTO> getAllSession() throws SQLException, ClassNotFoundException;

    String getNextId() throws SQLException, ClassNotFoundException;

    boolean delete(String id) throws SQLException, ClassNotFoundException;

    boolean save(SessionDTO sessionDTO) throws SQLException, ClassNotFoundException;

    boolean update(SessionDTO sessionDTO) throws SQLException, ClassNotFoundException;
}
