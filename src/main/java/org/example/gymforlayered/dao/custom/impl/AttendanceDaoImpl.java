package org.example.gymforlayered.dao.custom.impl;

import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dao.custom.AttendanceDAO;
import org.example.gymforlayered.entity.Attendance;
import org.example.gymforlayered.entity.DietPlan;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AttendanceDaoImpl implements AttendanceDAO {


    @Override
    public ArrayList<Attendance> getAll() throws SQLException, ClassNotFoundException {
        return (ArrayList<Attendance>) SQLUtil.executeQuery("select * from attendance");
    }

    @Override
    public boolean save(Attendance a) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into attendance values (?,?,?)", a.getAttendanceId(),a.getMemberId(),a.getDate());
    }

    @Override
    public boolean update(Attendance a) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into attendance values (?,?,?)", a.getAttendanceId(),a.getMemberId(),a.getDate());
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from attendance where attendance_id = ?", id);
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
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
    public Attendance search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }
}
