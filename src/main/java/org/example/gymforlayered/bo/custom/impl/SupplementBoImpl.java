package org.example.gymforlayered.bo.custom.impl;

import org.example.gymforlayered.bo.custom.BOFactory;
import org.example.gymforlayered.bo.custom.SupplementBO;
import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dto.SupplementDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SupplementBoImpl implements SupplementBO {

    SupplementBO supplementBO = (SupplementBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.SUPPLIMENT);

    @Override
    public ArrayList<SupplementDTO> getAllSuppliment() {
        return null;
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
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from supplement where supplementId=?", id);
    }

    @Override
    public boolean save(SupplementDTO supplementDTO) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into supplement values (?,?,?)", supplementDTO.getSupplimentId(),supplementDTO.getName(),supplementDTO.getQuantity());
    }

    @Override
    public boolean update(SupplementDTO supplementDTO) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into supplement values (?,?,?)", supplementDTO.getSupplimentId(),supplementDTO.getName(),supplementDTO.getQuantity());
    }
}
