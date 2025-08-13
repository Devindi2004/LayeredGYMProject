package org.example.gymforlayered.dao.custom.impl;

import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dao.custom.EquipmentDAO;
import org.example.gymforlayered.entity.ClassEquipment;
import org.example.gymforlayered.entity.DietPlan;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EquipmentDaoImpl implements EquipmentDAO {
    @Override
    public ArrayList<DietPlan> getAll() throws SQLException, ClassNotFoundException {
        return (ArrayList<ClassEquipment>) SQLUtil.executeQuery("select * from equipment");
    }

    @Override
    public boolean save(ClassEquipment e) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into equipment values (?,?,?,?,?)", e.getEquipId(),e.getSupplierId(),e.getClassId(),e.getName(),e.getType());

    }

    @Override
    public boolean update(ClassEquipment e) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into equipment values (?,?,?,?,?)", e.getEquipId(),e.getSupplierId(),e.getClassId(),e.getName(),e.getType());
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from equipment where equip_id = ?", id);
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        String result;
        ResultSet rs = SQLUtil.executeQuery("select equip_id from equipment order by equip_id DESC limit 1");
        char tableCharactor = 'E';
        if (rs.next()) {
            String lastId = rs.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            result = String.format("E%03d", nextIdNumber);
        } else {
            result = tableCharactor + "001";
        }
        return result;
    }

    @Override
    public ClassEquipment search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }
}
