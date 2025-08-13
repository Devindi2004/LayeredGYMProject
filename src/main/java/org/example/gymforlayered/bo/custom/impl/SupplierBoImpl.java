package org.example.gymforlayered.bo.custom.impl;

import javafx.collections.ObservableList;
import org.example.gymforlayered.bo.custom.SupplierBO;
import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dto.SupplierDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SupplierBoImpl implements SupplierBO {
    @Override
    public ArrayList<SupplierDTO> getAllSupplier() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.executeQuery("select * from supplier");
        ArrayList<SupplierDTO> supplierDTOS = new ArrayList<>();
        while (resultSet.next()) {
            SupplierDTO sp = new SupplierDTO(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4)

            );
            supplierDTOS.add(sp);
        }
        return supplierDTOS;
    }

    @Override
    public String getNextId() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select supplier_id from supplier order by supplier_id DESC limit 1");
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
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from supplier where supplier_id = ?", id);
    }

    @Override
    public boolean save(SupplierDTO supplierDTO) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into supplier values(?,?,?,?)", supplierDTO.getSupplierId(), supplierDTO.getName(), supplierDTO.getContact(), supplierDTO.getItem());
    }

    @Override
    public boolean update(SupplierDTO supplierDTO) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into supplier values(?,?,?,?)", supplierDTO.getSupplierId(), supplierDTO.getName(), supplierDTO.getContact(), supplierDTO.getItem());
    }

    @Override
    public ObservableList AllSupplierI() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.executeQuery("select * from supplier");
        ArrayList<SupplierDTO> supplierDTOS = new ArrayList<>();
        while (resultSet.next()) {
            SupplierDTO sp = new SupplierDTO(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4)

            );
            supplierDTOS.add(sp);
        }
        return (ObservableList) supplierDTOS;
    }
}
