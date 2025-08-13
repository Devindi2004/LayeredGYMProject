package org.example.gymforlayered.dao.custom.impl;

import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dao.custom.TrainerDAO;
import org.example.gymforlayered.dto.SupplierDTO;
import org.example.gymforlayered.entity.DietPlan;
import org.example.gymforlayered.entity.Trainer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TrainerDaoImpl implements TrainerDAO {
    @Override
    public ArrayList<DietPlan> getAll() throws SQLException, ClassNotFoundException {
        return (ArrayList<SupplierDTO>) SQLUtil.executeQuery("select * from trainer");
    }

    @Override
    public boolean save(Trainer t) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into trainer values (?,?,?,?)", t.getTrainerId(),t.getName(),t.getContact(),t.getSpecialization());

    }

    @Override
    public boolean update(Trainer t) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("update trainer set name = ?, contact = ?,specialization  = ? WHERE trainer_id = ?", t.getName(), t.getContact(), t.getSpecialization(),t.getTrainerId());

    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from trainer where trainer_id = ?", id);
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select trainer_id from trainer order by trainer_id DESC limit 1");
        char tableCharactor = 'T';
        if (rs.next()) {
            String lastId = rs.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            return String.format("T%03d", nextIdNumber);
        }
        return tableCharactor + "001";
    }

    @Override
    public Trainer search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }
}
