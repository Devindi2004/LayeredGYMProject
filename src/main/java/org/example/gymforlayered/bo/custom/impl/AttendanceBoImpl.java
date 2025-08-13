package org.example.gymforlayered.bo.custom.impl;

import org.example.gymforlayered.bo.custom.AttendanceBO;
import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dto.AttendanceDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AttendanceBoImpl implements AttendanceBO {
    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from attendance where attendance_id = ?", id);
    }

    @Override
    public boolean save(AttendanceDTO attendanceDTO) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into attendance values (?,?,?)", attendanceDTO.getAttendanceId(),attendanceDTO.getMemberId(),attendanceDTO.getDate());
    }

    @Override
    public boolean update(AttendanceDTO attendanceDTO) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into attendance values (?,?,?)", attendanceDTO.getAttendanceId(),attendanceDTO.getMemberId(),attendanceDTO.getDate());
    }

    @Override
    public String getNextId() throws SQLException, ClassNotFoundException {
        String result;
        ResultSet rs = SQLUtil.executeQuery("select attendance_id from attendance order by attendance_id DESC limit 1");
        char tableCharactor = 'A';
        if (rs.next()) {
            String lastId = rs.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            result = String.format("A%03d", nextIdNumber);
        } else {
            result = tableCharactor + "001";
        }
        return result;
    }

    @Override
    public ArrayList<AttendanceDTO> getAllAttendance() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.executeQuery("select * from attendance");
        ArrayList<AttendanceDTO> attendanceDTOS = new ArrayList<>();
        while (resultSet.next()) {
            AttendanceDTO at = new AttendanceDTO(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3)

            );
            attendanceDTOS.add(at);
        }
        return attendanceDTOS;
    }
}
