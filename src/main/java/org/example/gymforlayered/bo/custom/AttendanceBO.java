package org.example.gymforlayered.bo.custom;

import org.example.gymforlayered.bo.SuperBO;
import org.example.gymforlayered.dto.AttendanceDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface AttendanceBO extends SuperBO {
    boolean delete(String id) throws SQLException, ClassNotFoundException;

    boolean save(AttendanceDTO attendanceDTO) throws SQLException, ClassNotFoundException;

    boolean update(AttendanceDTO attendanceDTO) throws SQLException, ClassNotFoundException;

    String getNextId() throws SQLException, ClassNotFoundException;

    ArrayList<AttendanceDTO> getAllAttendance() throws SQLException, ClassNotFoundException;
}
