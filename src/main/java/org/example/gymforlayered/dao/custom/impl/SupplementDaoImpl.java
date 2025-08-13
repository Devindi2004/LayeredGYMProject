package org.example.gymforlayered.dao.custom.impl;

import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dao.custom.SupplementDAO;
import org.example.gymforlayered.entity.DietPlan;
import org.example.gymforlayered.entity.Supplement;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SupplementDaoImpl implements SupplementDAO {
    @Override
    public ArrayList<DietPlan> getAll() throws SQLException, ClassNotFoundException {
        return (ArrayList<Supplement>) SQLUtil.executeQuery("select * from supplement");
    }

    @Override
    public boolean save(Supplement customerDTO) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into supplement values (?,?,?)", customerDTO.getSupplimentId(),customerDTO.getName(),customerDTO.getQuantity());
    }

    @Override
    public boolean update(Supplement customerDTO) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into supplement values (?,?,?)", customerDTO.getSupplimentId(),customerDTO.getName(),customerDTO.getQuantity());
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from supplement where supplementId=?", id);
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
    public Supplement search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }
}
