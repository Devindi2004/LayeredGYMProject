package org.example.gymforlayered.bo.custom.impl;

import org.example.gymforlayered.bo.custom.EquipmentBO;
import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dto.EquipmentDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EquipmentBoImpl implements EquipmentBO {
    @Override
    public ArrayList<EquipmentDTO> getAllequipment() throws SQLException, ClassNotFoundException {
        return (ArrayList<EquipmentDTO>) SQLUtil.executeQuery("select * from equipment");
    }

    @Override
    public String getNextId() throws SQLException, ClassNotFoundException {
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
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from equipment where equip_id = ?", id);
    }

    @Override
    public boolean save(EquipmentDTO e) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into equipment values (?,?,?,?,?)", e.getEquipId(),e.getSupplierId(),e.getClassId(),e.getName(),e.getType());
    }

    @Override
    public boolean update(EquipmentDTO e) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into equipment values (?,?,?,?,?)", e.getEquipId(),e.getSupplierId(),e.getClassId(),e.getName(),e.getType());
    }
}
